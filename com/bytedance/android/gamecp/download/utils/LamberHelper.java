package com.bytedance.android.gamecp.download.utils;

import X.C2380431I0g;

/* loaded from: classes49.dex */
public final class LamberHelper {
    public static final double[] LIZ = {-1.0d, 2.331643981597124d, -1.8121878856393634d, 1.9366311144923598d, -2.3535512018816145d, 3.0668589010506317d, -4.175335600258177d, 5.858023729874774d, -8.401032217523978d, 12.25075350131446d, -18.10069701247244d, 27.029044799010563d};

    public enum GSL_RETURN {
        GSL_SUCCESS,
        GSL_EMAXITER,
        GSL_EDOM
    }

    public static double LIZJ(double d) {
        double[] dArr = LIZ;
        return dArr[0] + (d * (dArr[1] + ((dArr[2] + ((dArr[3] + ((dArr[4] + ((dArr[5] + ((dArr[6] + ((dArr[7] + ((dArr[8] + ((dArr[9] + ((dArr[10] + (dArr[11] * d)) * d)) * d)) * d)) * d)) * d)) * d)) * d)) * d)) * d)));
    }

    public static double LIZ(double d) {
        double dLIZJ;
        GSL_RETURN gsl_returnLIZIZ;
        double dLog;
        C2380431I0g c2380431I0g = new C2380431I0g();
        if (d > 0.0d) {
            double d2 = 0.36787944117144233d + d;
            if (d2 < 0.0d) {
                c2380431I0g.LIZ = -1.0d;
                Math.sqrt(-d2);
                gsl_returnLIZIZ = GSL_RETURN.GSL_EDOM;
            } else if (d2 == 0.0d) {
                c2380431I0g.LIZ = -1.0d;
                gsl_returnLIZIZ = GSL_RETURN.GSL_SUCCESS;
            } else if (d2 < 0.001d) {
                double dLIZJ2 = LIZJ(Math.sqrt(d2));
                c2380431I0g.LIZ = dLIZJ2;
                Math.abs(dLIZJ2);
                gsl_returnLIZIZ = GSL_RETURN.GSL_SUCCESS;
            } else {
                if (d < 1.0d) {
                    double dSqrt = Math.sqrt(d2 * 5.43656365691809d);
                    dLog = (dSqrt * (((((11.0d * dSqrt) / 72.0d) - 0.3333333333333333d) * dSqrt) + 1.0d)) - 1.0d;
                } else {
                    dLog = Math.log(d);
                    if (d > 3.0d) {
                        dLog -= Math.log(dLog);
                    }
                }
                gsl_returnLIZIZ = LIZIZ(d, dLog, 10, c2380431I0g);
            }
        } else if (d == 0.0d) {
            c2380431I0g.LIZ = 0.0d;
            gsl_returnLIZIZ = GSL_RETURN.GSL_SUCCESS;
        } else {
            double d3 = 0.36787944117144233d + d;
            if (d3 < 0.0d) {
                c2380431I0g.LIZ = -1.0d;
                Math.sqrt(-d3);
                gsl_returnLIZIZ = GSL_RETURN.GSL_EDOM;
            } else {
                if (d < -1.0E-6d) {
                    dLIZJ = LIZJ(-Math.sqrt(d3));
                    if (d3 < 0.003d) {
                        c2380431I0g.LIZ = dLIZJ;
                        Math.abs(dLIZJ);
                        gsl_returnLIZIZ = GSL_RETURN.GSL_SUCCESS;
                    }
                } else {
                    double dLog2 = Math.log(-d);
                    double dLog3 = Math.log(-dLog2);
                    dLIZJ = (dLog2 - dLog3) + (dLog3 / dLog2);
                }
                gsl_returnLIZIZ = LIZIZ(d, dLIZJ, 32, c2380431I0g);
            }
        }
        if (gsl_returnLIZIZ != GSL_RETURN.GSL_EMAXITER) {
            return c2380431I0g.LIZ;
        }
        throw new RuntimeException("Too many iterations");
    }

    public static GSL_RETURN LIZIZ(double d, double d2, int i, C2380431I0g c2380431I0g) {
        double d3;
        double d4 = d2;
        for (int i2 = 0; i2 < i; i2++) {
            double dExp = Math.exp(d4);
            double d5 = d4 + 1.0d;
            double d6 = (d4 * dExp) - d;
            if (d4 > 0.0d) {
                d3 = (d6 / d5) / dExp;
            } else {
                d3 = d6 / ((dExp * d5) - ((((d5 + 1.0d) * 0.5d) * d6) / d5));
            }
            d4 -= d3;
            if (Math.abs(d3) < Math.max(Math.abs(d4), 1.0d / (Math.abs(d5) * dExp)) * 2.220446049250313E-15d) {
                c2380431I0g.LIZ = d4;
                return GSL_RETURN.GSL_SUCCESS;
            }
        }
        c2380431I0g.LIZ = d4;
        Math.abs(d4);
        return GSL_RETURN.GSL_EMAXITER;
    }
}
