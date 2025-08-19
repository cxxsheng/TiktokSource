package X;

import android.os.SystemClock;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244590iNq {
    public static final ConcurrentHashMap<Integer, C0UP4> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C0UP4> LIZIZ = new ConcurrentHashMap<>();
    public static final HashSet<Integer> LIZJ;
    public static final HashSet<String> LIZLLL;

    static {
        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(100400);
        hashSet.add(100401);
        hashSet.add(100403);
        hashSet.add(100200);
        hashSet.add(100200);
        hashSet.add(100100);
        hashSet.add(100101);
        LIZJ = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("camera_open");
        hashSet2.add("camera_close");
        hashSet2.add("audio_start");
        hashSet2.add("audio_stop");
        hashSet2.add("audio_release");
        hashSet2.add("mediaRecord_start");
        hashSet2.add("mediaRecord_stop");
        hashSet2.add("mediaRecord_release");
        LIZLLL = hashSet2;
    }

    public static void LIZIZ(CertContext certContext) {
        Cert cert = certContext.getCert();
        if (cert != null && cert.certToken() != null) {
            certContext.getApiId();
            if (LIZJ.contains(Integer.valueOf(certContext.getApiId()))) {
                int apiId = certContext.getApiId();
                Cert cert2 = certContext.getCert();
                if (cert2 == null) {
                    Intrinsics.throwNpe();
                }
                String strCertToken = cert2.certToken();
                if (strCertToken == null) {
                    Intrinsics.throwNpe();
                }
                LIZ.put(Integer.valueOf(apiId), new C0UP4(strCertToken, SystemClock.elapsedRealtime()));
                return;
            }
            if (certContext.getEntryToken() == null) {
                return;
            }
            HashSet<String> hashSet = LIZLLL;
            String entryToken = certContext.getEntryToken();
            if (entryToken == null) {
                Intrinsics.throwNpe();
            }
            if (!hashSet.contains(entryToken)) {
                return;
            }
            String entryToken2 = certContext.getEntryToken();
            if (entryToken2 == null) {
                Intrinsics.throwNpe();
            }
            Cert cert3 = certContext.getCert();
            if (cert3 == null) {
                Intrinsics.throwNpe();
            }
            String strCertToken2 = cert3.certToken();
            if (strCertToken2 == null) {
                Intrinsics.throwNpe();
            }
            LIZIZ.put(entryToken2, new C0UP4(strCertToken2, SystemClock.elapsedRealtime()));
        }
    }

    public static String LIZ(int i) {
        String str = null;
        switch (i) {
            case 100100:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap = LIZ;
                C0UP4 c0up4 = concurrentHashMap.get(100100);
                if (c0up4 != null && c0up4.LIZ != null) {
                    C0UP4 c0up42 = concurrentHashMap.get(100100);
                    if (c0up42 != null) {
                        str = c0up42.LIZ;
                    }
                    concurrentHashMap.remove(100100);
                    return str;
                }
                ConcurrentHashMap<String, C0UP4> concurrentHashMap2 = LIZIZ;
                C0UP4 c0up43 = concurrentHashMap2.get("camera_open");
                if (c0up43 != null) {
                    str = c0up43.LIZ;
                }
                concurrentHashMap2.remove("camera_open");
                return str;
            case 100101:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap3 = LIZ;
                C0UP4 c0up44 = concurrentHashMap3.get(100101);
                if (c0up44 != null && c0up44.LIZ != null) {
                    C0UP4 c0up45 = concurrentHashMap3.get(100101);
                    if (c0up45 != null) {
                        str = c0up45.LIZ;
                    }
                    concurrentHashMap3.remove(100101);
                    return str;
                }
                ConcurrentHashMap<String, C0UP4> concurrentHashMap4 = LIZIZ;
                C0UP4 c0up46 = concurrentHashMap4.get("camera_close");
                if (c0up46 != null) {
                    str = c0up46.LIZ;
                }
                concurrentHashMap4.remove("camera_close");
                return str;
            case 100200:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap5 = LIZ;
                C0UP4 c0up47 = concurrentHashMap5.get(100200);
                if (c0up47 != null && c0up47.LIZ != null) {
                    C0UP4 c0up48 = concurrentHashMap5.get(100200);
                    if (c0up48 != null) {
                        str = c0up48.LIZ;
                    }
                    concurrentHashMap5.remove(100200);
                    return str;
                }
                ConcurrentHashMap<String, C0UP4> concurrentHashMap6 = LIZIZ;
                C0UP4 c0up49 = concurrentHashMap6.get("camera_open");
                if (c0up49 != null) {
                    str = c0up49.LIZ;
                }
                concurrentHashMap6.remove("camera_open");
                return str;
            case 100201:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap7 = LIZ;
                C0UP4 c0up410 = concurrentHashMap7.get(100201);
                if (c0up410 != null && c0up410.LIZ != null) {
                    C0UP4 c0up411 = concurrentHashMap7.get(100201);
                    if (c0up411 != null) {
                        str = c0up411.LIZ;
                    }
                    concurrentHashMap7.remove(100201);
                    return str;
                }
                ConcurrentHashMap<String, C0UP4> concurrentHashMap8 = LIZIZ;
                C0UP4 c0up412 = concurrentHashMap8.get("camera_close");
                if (c0up412 != null) {
                    str = c0up412.LIZ;
                }
                concurrentHashMap8.remove("camera_close");
                return str;
            case 100400:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap9 = LIZ;
                C0UP4 c0up413 = concurrentHashMap9.get(100400);
                if (c0up413 != null && c0up413.LIZ != null) {
                    C0UP4 c0up414 = concurrentHashMap9.get(100400);
                    if (c0up414 != null) {
                        str = c0up414.LIZ;
                    }
                    concurrentHashMap9.remove(100400);
                } else {
                    ConcurrentHashMap<String, C0UP4> concurrentHashMap10 = LIZIZ;
                    C0UP4 c0up415 = concurrentHashMap10.get("audio_start");
                    if (c0up415 != null && c0up415.LIZ != null) {
                        C0UP4 c0up416 = concurrentHashMap10.get("audio_start");
                        if (c0up416 != null) {
                            str = c0up416.LIZ;
                        }
                        concurrentHashMap10.remove("audio_start");
                        return str;
                    }
                }
                return str;
            case 100401:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap11 = LIZ;
                C0UP4 c0up417 = concurrentHashMap11.get(100401);
                if (c0up417 != null && c0up417.LIZ != null) {
                    C0UP4 c0up418 = concurrentHashMap11.get(100401);
                    if (c0up418 != null) {
                        str = c0up418.LIZ;
                    }
                    concurrentHashMap11.remove(100401);
                } else {
                    ConcurrentHashMap<String, C0UP4> concurrentHashMap12 = LIZIZ;
                    C0UP4 c0up419 = concurrentHashMap12.get("audio_stop");
                    if (c0up419 != null && c0up419.LIZ != null) {
                        C0UP4 c0up420 = concurrentHashMap12.get("audio_stop");
                        if (c0up420 != null) {
                            str = c0up420.LIZ;
                        }
                        concurrentHashMap12.remove("audio_stop");
                        return str;
                    }
                }
                return str;
            case 100403:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap13 = LIZ;
                C0UP4 c0up421 = concurrentHashMap13.get(100403);
                if (c0up421 != null && c0up421.LIZ != null) {
                    C0UP4 c0up422 = concurrentHashMap13.get(100403);
                    if (c0up422 != null) {
                        str = c0up422.LIZ;
                    }
                    concurrentHashMap13.remove(100403);
                } else {
                    ConcurrentHashMap<String, C0UP4> concurrentHashMap14 = LIZIZ;
                    C0UP4 c0up423 = concurrentHashMap14.get("audio_release");
                    if (c0up423 != null && c0up423.LIZ != null) {
                        C0UP4 c0up424 = concurrentHashMap14.get("audio_release");
                        if (c0up424 != null) {
                            str = c0up424.LIZ;
                        }
                        concurrentHashMap14.remove("audio_release");
                        return str;
                    }
                }
                return str;
            case 100501:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap15 = LIZ;
                C0UP4 c0up425 = concurrentHashMap15.get(100501);
                if (c0up425 != null && c0up425.LIZ != null) {
                    C0UP4 c0up426 = concurrentHashMap15.get(100501);
                    if (c0up426 != null) {
                        str = c0up426.LIZ;
                    }
                    concurrentHashMap15.remove(100501);
                } else {
                    ConcurrentHashMap<String, C0UP4> concurrentHashMap16 = LIZIZ;
                    C0UP4 c0up427 = concurrentHashMap16.get("mediaRecord_release");
                    if (c0up427 != null && c0up427.LIZ != null) {
                        C0UP4 c0up428 = concurrentHashMap16.get("mediaRecord_release");
                        if (c0up428 != null) {
                            str = c0up428.LIZ;
                        }
                        concurrentHashMap16.remove("mediaRecord_release");
                        return str;
                    }
                }
                return str;
            case 100502:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap17 = LIZ;
                C0UP4 c0up429 = concurrentHashMap17.get(100502);
                if (c0up429 != null && c0up429.LIZ != null) {
                    C0UP4 c0up430 = concurrentHashMap17.get(100502);
                    if (c0up430 != null) {
                        str = c0up430.LIZ;
                    }
                    concurrentHashMap17.remove(100502);
                } else {
                    ConcurrentHashMap<String, C0UP4> concurrentHashMap18 = LIZIZ;
                    C0UP4 c0up431 = concurrentHashMap18.get("mediaRecord_start");
                    if (c0up431 != null && c0up431.LIZ != null) {
                        C0UP4 c0up432 = concurrentHashMap18.get("mediaRecord_start");
                        if (c0up432 != null) {
                            str = c0up432.LIZ;
                        }
                        concurrentHashMap18.remove("mediaRecord_start");
                        return str;
                    }
                }
                return str;
            case 100503:
                ConcurrentHashMap<Integer, C0UP4> concurrentHashMap19 = LIZ;
                C0UP4 c0up433 = concurrentHashMap19.get(100503);
                if (c0up433 != null && c0up433.LIZ != null) {
                    C0UP4 c0up434 = concurrentHashMap19.get(100503);
                    if (c0up434 != null) {
                        str = c0up434.LIZ;
                    }
                    concurrentHashMap19.remove(100503);
                } else {
                    ConcurrentHashMap<String, C0UP4> concurrentHashMap20 = LIZIZ;
                    C0UP4 c0up435 = concurrentHashMap20.get("mediaRecord_stop");
                    if (c0up435 != null && c0up435.LIZ != null) {
                        C0UP4 c0up436 = concurrentHashMap20.get("mediaRecord_stop");
                        if (c0up436 != null) {
                            str = c0up436.LIZ;
                        }
                        concurrentHashMap20.remove("mediaRecord_stop");
                        return str;
                    }
                }
                return str;
            default:
                return null;
        }
    }
}
