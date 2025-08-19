package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.SeekBarAlphaAdjustExperiment;
import com.ss.android.ugc.aweme.experiment.SeekBarUiLighterAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarAnimateState;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0tl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681790tl0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(boolean z) {
        if (((Boolean) SeekBarAlphaAdjustExperiment.LIZIZ.getValue()).booleanValue() && !C2077807yH.LIZ() && !z) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(boolean z) {
        if (((Boolean) SeekBarAlphaAdjustExperiment.LIZ.getValue()).booleanValue() && !C2077807yH.LIZ() && !z) {
            return true;
        }
        return false;
    }

    public static boolean LJ(boolean z) {
        if (((Number) SeekBarAlphaAdjustExperiment.LIZJ.getValue()).intValue() == 5 && !C2077807yH.LIZ() && !z) {
            return true;
        }
        return false;
    }

    public static SeekBarAnimateState LIZ(Aweme aweme) {
        Video video;
        String meta;
        Double d;
        Double d2;
        Double d3;
        Double d4;
        Double d5;
        Double d6;
        Double d7;
        Video video2;
        if (((Number) SeekBarAlphaAdjustExperiment.LIZJ.getValue()).intValue() == 1) {
            SeekBarAnimateState.LJJ.getClass();
            return SeekBarAnimateState.LJJIIJZLJL;
        }
        String meta2 = null;
        Double d8 = null;
        Double d9 = null;
        Double d10 = null;
        meta2 = null;
        try {
            String str = "";
            if (aweme == null || (video2 = aweme.getVideo()) == null || (meta = video2.getMeta()) == null) {
                meta = "";
            }
            String strOptString = new JSONObject(meta).optString("title_info");
            if (strOptString != null) {
                str = strOptString;
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("progress_bar");
            if (jSONArrayOptJSONArray != null) {
                int iIntValue = ((Number) SeekBarAlphaAdjustExperiment.LIZJ.getValue()).intValue();
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue == 4) {
                            Object obj = jSONArrayOptJSONArray.get(0);
                            if (obj instanceof Double) {
                                d6 = (Double) obj;
                            } else {
                                d6 = null;
                            }
                            Object obj2 = jSONArrayOptJSONArray.get(1);
                            if (obj2 instanceof Double) {
                                d7 = (Double) obj2;
                            } else {
                                d7 = null;
                            }
                            Object obj3 = jSONArrayOptJSONArray.get(2);
                            if (obj3 instanceof Double) {
                                d8 = (Double) obj3;
                            }
                            int iLIZIZ = LIZIZ(d6, d7, d8);
                            if (iLIZIZ != 0) {
                                if (iLIZIZ != 1) {
                                    if (iLIZIZ != 2) {
                                        if (iLIZIZ != 3) {
                                            if (iLIZIZ != 4) {
                                                SeekBarAnimateState.LJJ.getClass();
                                                return SeekBarAnimateState.LJJJJJL;
                                            }
                                            SeekBarAnimateState.LJJ.getClass();
                                            return SeekBarAnimateState.LJJJJ;
                                        }
                                        SeekBarAnimateState.LJJ.getClass();
                                        return SeekBarAnimateState.LJJJJI;
                                    }
                                    SeekBarAnimateState.LJJ.getClass();
                                    return SeekBarAnimateState.LJJJJIZL;
                                }
                                SeekBarAnimateState.LJJ.getClass();
                                return SeekBarAnimateState.LJJJJJ;
                            }
                            SeekBarAnimateState.LJJ.getClass();
                            return SeekBarAnimateState.LJJJJJL;
                        }
                    } else {
                        if (((C1681870tl8) SeekBarUiLighterAB.LIZIZ.getValue()).LIZJ()) {
                            Object obj4 = jSONArrayOptJSONArray.get(0);
                            if (obj4 instanceof Double) {
                                d4 = (Double) obj4;
                            } else {
                                d4 = null;
                            }
                            Object obj5 = jSONArrayOptJSONArray.get(1);
                            if (obj5 instanceof Double) {
                                d5 = (Double) obj5;
                            } else {
                                d5 = null;
                            }
                            Object obj6 = jSONArrayOptJSONArray.get(2);
                            if (obj6 instanceof Double) {
                                d9 = (Double) obj6;
                            }
                            int iLIZIZ2 = LIZIZ(d4, d5, d9);
                            if (iLIZIZ2 != 0) {
                                if (iLIZIZ2 != 1) {
                                    if (iLIZIZ2 != 2) {
                                        if (iLIZIZ2 != 3) {
                                            if (iLIZIZ2 != 4) {
                                                SeekBarAnimateState.LJJ.getClass();
                                                return SeekBarAnimateState.LJJJ;
                                            }
                                            SeekBarAnimateState.LJJ.getClass();
                                            return SeekBarAnimateState.LJJIJL;
                                        }
                                        SeekBarAnimateState.LJJ.getClass();
                                        return SeekBarAnimateState.LJJIJLIJ;
                                    }
                                    SeekBarAnimateState.LJJ.getClass();
                                    return SeekBarAnimateState.LJJIL;
                                }
                                SeekBarAnimateState.LJJ.getClass();
                                return SeekBarAnimateState.LJJIZ;
                            }
                            SeekBarAnimateState.LJJ.getClass();
                            return SeekBarAnimateState.LJJJ;
                        }
                        Object obj7 = jSONArrayOptJSONArray.get(0);
                        if (obj7 instanceof Double) {
                            d2 = (Double) obj7;
                        } else {
                            d2 = null;
                        }
                        Object obj8 = jSONArrayOptJSONArray.get(1);
                        if (obj8 instanceof Double) {
                            d3 = (Double) obj8;
                        } else {
                            d3 = null;
                        }
                        Object obj9 = jSONArrayOptJSONArray.get(2);
                        if (obj9 instanceof Double) {
                            d10 = (Double) obj9;
                        }
                        int iLIZIZ3 = LIZIZ(d2, d3, d10);
                        if (iLIZIZ3 != 0) {
                            if (iLIZIZ3 != 1) {
                                if (iLIZIZ3 != 2) {
                                    if (iLIZIZ3 != 3) {
                                        if (iLIZIZ3 != 4) {
                                            SeekBarAnimateState.LJJ.getClass();
                                            return SeekBarAnimateState.LJJIJIL;
                                        }
                                        SeekBarAnimateState.LJJ.getClass();
                                        return SeekBarAnimateState.LJJIIZI;
                                    }
                                    SeekBarAnimateState.LJJ.getClass();
                                    return SeekBarAnimateState.LJJIJ;
                                }
                                SeekBarAnimateState.LJJ.getClass();
                                return SeekBarAnimateState.LJJIJIIJI;
                            }
                            SeekBarAnimateState.LJJ.getClass();
                            return SeekBarAnimateState.LJJIJIIJIL;
                        }
                        SeekBarAnimateState.LJJ.getClass();
                        return SeekBarAnimateState.LJJIJIL;
                    }
                } else {
                    Object obj10 = jSONArrayOptJSONArray.get(1);
                    if ((obj10 instanceof Double) && (d = (Double) obj10) != null) {
                        if (d.doubleValue() > 200.0d) {
                            SeekBarAnimateState.LJJ.getClass();
                            return SeekBarAnimateState.LJJIIZ;
                        }
                        SeekBarAnimateState.LJJ.getClass();
                        return SeekBarAnimateState.LJJJJLI;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.h.see9", "gadjsty", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SeekBarAlphaAdjustHelper: parse err: ");
            if (aweme != null && (video = aweme.getVideo()) != null) {
                meta2 = video.getMeta();
            }
            sb.append(meta2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        if (((C1681870tl8) SeekBarUiLighterAB.LIZIZ.getValue()).LIZJ()) {
            SeekBarAnimateState.LJJ.getClass();
            return SeekBarAnimateState.LJJJI;
        }
        SeekBarAnimateState.LJJ.getClass();
        return SeekBarAnimateState.LJJJJLI;
    }

    public static int LIZIZ(Double d, Double d2, Double d3) {
        if (d != null) {
            d.doubleValue();
            if (d2 != null) {
                d2.doubleValue();
                if (d3 != null) {
                    d3.doubleValue();
                    float f = 0.5f;
                    double dDoubleValue = d2.doubleValue() * 0.5f;
                    double d4 = 30;
                    if (d2.doubleValue() - d.doubleValue() > d4) {
                        dDoubleValue += d.doubleValue() * 0.2f;
                    }
                    if (d3.doubleValue() - d2.doubleValue() > d4) {
                        dDoubleValue += d3.doubleValue() * 0.2f;
                        f = 0.7f;
                    }
                    return (int) (((dDoubleValue / f) + 31.875f) / 63.75f);
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }
}
