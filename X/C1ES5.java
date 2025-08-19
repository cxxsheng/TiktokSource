package X;

import android.graphics.Paint;
import android.util.JsonReader;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.util.Locale;

/* renamed from: X.1ES5, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ES5 {
    public static final C2285581ERl LIZ = new AbstractC2285721ERz<C1ERH>() { // from class: X.1ERl
        @Override // X.AbstractC2285721ERz
        public final C1ERH LIZIZ(JsonReader jsonReader) throws IOException {
            jsonReader.beginObject();
            C2285591ERm c2285591ERm = new C2285591ERm();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                switch (strNextName.hashCode()) {
                    case -1923169788:
                        if (!strNextName.equals("animation_group")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJII = jsonReader.nextInt();
                            break;
                        }
                    case -1833928446:
                        if (!strNextName.equals("effects")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            jsonReader.beginObject();
                            C1ERY c1ery = new C1ERY();
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                strNextName2.getClass();
                                if (!strNextName2.equals("gradient")) {
                                    jsonReader.skipValue();
                                } else {
                                    c1ery.LIZ = C2285521ERf.LIZ(jsonReader);
                                }
                            }
                            jsonReader.endObject();
                            c2285591ERm.LJIIJ = new C1ERW(c1ery.LIZ);
                            break;
                        }
                    case -1806353256:
                        if (!strNextName.equals("from_frame")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LIZLLL = (float) jsonReader.nextDouble();
                            break;
                        }
                    case -1530780935:
                        if (!strNextName.equals("timing_curves")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJI = C2285621ERp.LIZIZ(jsonReader);
                            break;
                        }
                    case -1446309207:
                        if (!strNextName.equals("to_frame")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJ = (float) jsonReader.nextDouble();
                            break;
                        }
                    case -259686756:
                        if (!strNextName.equals("stroke_color")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jsonReader.nextString());
                            break;
                        }
                    case -247981657:
                        if (!strNextName.equals("fill_color")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jsonReader.nextString());
                            break;
                        }
                    case -241402625:
                        if (!strNextName.equals("stroke_width")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LIZJ = (float) jsonReader.nextDouble();
                            break;
                        }
                    case 3373707:
                        if (!strNextName.equals("name")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            jsonReader.nextString();
                            break;
                        }
                    case 94742904:
                        if (!strNextName.equals("class")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJIIJJI = jsonReader.nextString();
                            break;
                        }
                    case 152226438:
                        if (!strNextName.equals("key_frames")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJFF = C1ES6.LIZ.LIZ(jsonReader);
                            break;
                        }
                    case 574151256:
                        if (!strNextName.equals("feature_animations")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJIIIZ = C1ES1.LIZ.LIZ(jsonReader);
                            break;
                        }
                    case 725843758:
                        if (!strNextName.equals("stroke_line_cap")) {
                            jsonReader.skipValue();
                            break;
                        } else {
                            c2285591ERm.LJIIIIZZ = Paint.Cap.valueOf(jsonReader.nextString().toUpperCase(Locale.US));
                            break;
                        }
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            return new C1ERH(c2285591ERm.LIZ, c2285591ERm.LIZIZ, c2285591ERm.LIZJ, c2285591ERm.LIZLLL, c2285591ERm.LJ, c2285591ERm.LJFF, c2285591ERm.LJI, c2285591ERm.LJII, c2285591ERm.LJIIIIZZ, c2285591ERm.LJIIIZ, c2285591ERm.LJIIJ, c2285591ERm.LJIIJJI);
        }
    };
}
