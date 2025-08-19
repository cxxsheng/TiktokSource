package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.security.privicy.CheckResult;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperiment;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckExperimentConfig;
import com.ss.android.ugc.aweme.im.security.privicy.ImCheckerReporter;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0vNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744180vNd {
    public static final List<InterfaceC1744250vNk> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1744250vNk[]{new InterfaceC1744250vNk() { // from class: X.0vNb
        @Override // X.InterfaceC1744250vNk
        public final String getTag() {
            return "white_list";
        }

        @Override // X.InterfaceC1744250vNk
        public final CheckResult LIZ(C1744130vNY checkContext, C1744100vNV c1744100vNV) {
            LinkScene linkScene;
            Intrinsics.checkNotNullParameter(checkContext, "checkContext");
            if (c1744100vNV != null) {
                linkScene = c1744100vNV.LIZIZ;
            } else {
                linkScene = null;
            }
            if (linkScene == LinkScene.WHITE_LIST) {
                return CheckResult.RESULT_OK;
            }
            return CheckResult.RESULT_CONTINUE;
        }
    }, new InterfaceC1744250vNk() { // from class: X.0vNZ
        @Override // X.InterfaceC1744250vNk
        public final String getTag() {
            return "ignore_share";
        }

        @Override // X.InterfaceC1744250vNk
        public final CheckResult LIZ(C1744130vNY checkContext, C1744100vNV c1744100vNV) {
            C1724620us5 c1724620us5;
            Intrinsics.checkNotNullParameter(checkContext, "checkContext");
            C1724660us9 c1724660us9 = checkContext.LIZJ;
            if ((c1724660us9 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us9) != null) {
                Map<String, String> map = c1724620us5.LJJIFFI;
                if (map != null && map.containsKey("send_from_share") && ((C1744120vNX) ImAbSendMessageCheckExperiment.LIZIZ.getValue()).LIZIZ()) {
                    return CheckResult.RESULT_OK;
                }
                return CheckResult.RESULT_CONTINUE;
            }
            return CheckResult.RESULT_CONTINUE;
        }
    }, new InterfaceC1744250vNk() { // from class: X.0vNa
        @Override // X.InterfaceC1744250vNk
        public final String getTag() {
            return "link_check";
        }

        @Override // X.InterfaceC1744250vNk
        public final CheckResult LIZ(C1744130vNY checkContext, C1744100vNV c1744100vNV) {
            Intrinsics.checkNotNullParameter(checkContext, "checkContext");
            if (c1744100vNV == null) {
                return CheckResult.RESULT_CONTINUE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check by link strategy cid: ");
            sb.append(checkContext.LIZ);
            sb.append(" msgType:");
            sb.append(checkContext.LIZIZ);
            sb.append(" scene: ");
            sb.append(c1744100vNV.LIZIZ);
            IMLog.i("IMMessageChecker", StringBuilderCache.release(sb));
            if (c1744100vNV.LIZLLL.contains(checkContext.LIZ)) {
                return CheckResult.RESULT_OK;
            }
            return CheckResult.RESULT_WARMING;
        }
    }, new InterfaceC1744250vNk() { // from class: X.0vNe
        @Override // X.InterfaceC1744250vNk
        public final String getTag() {
            return "top_chat";
        }

        @Override // X.InterfaceC1744250vNk
        public final CheckResult LIZ(C1744130vNY checkContext, C1744100vNV c1744100vNV) {
            String str;
            String str2;
            Object next;
            Boolean boolValueOf;
            Map<String, String> map;
            Integer num;
            Intrinsics.checkNotNullParameter(checkContext, "checkContext");
            if (c1744100vNV != null) {
                return CheckResult.RESULT_CONTINUE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("linker check by top room ");
            sb.append(checkContext.LIZ);
            IMLog.i("IMMessageChecker", StringBuilderCache.release(sb));
            List<C1744240vNj> list = C1744220vNh.LIZ;
            C1744240vNj c1744240vNj = (C1744240vNj) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (c1744240vNj == null) {
                return CheckResult.RESULT_CONTINUE;
            }
            C1724660us9 c1724660us9 = checkContext.LIZJ;
            C1744210vNg c1744210vNg = ImAbSendMessageCheckExperimentConfig.LIZ;
            Boolean boolValueOf2 = null;
            if (c1724660us9 != null) {
                str = c1724660us9.LIZ;
                str2 = c1724660us9.LIZIZ;
            } else {
                str = null;
                str2 = null;
            }
            boolean zContains = CollectionsKt___CollectionsKt.contains(ImAbSendMessageCheckExperimentConfig.LIZ().LIZ(), str);
            boolean z = false;
            if (zContains || CollectionsKt___CollectionsKt.contains(ImAbSendMessageCheckExperimentConfig.LIZ().LIZIZ(), str2) || (c1724660us9 == null ? !(((map = checkContext.LIZLLL) == null || (map.get("co_play_mini_messasge") == null && map.get("a:co_play") == null)) && ((num = checkContext.LIZIZ) == null || num.intValue() != 84)) : ((LinkedHashMap) c1724660us9.LJIIJJI).get("has_enter_chat_time") != null)) {
                z = true;
            }
            if (Intrinsics.areEqual(c1744240vNj.LIZ, checkContext.LIZ)) {
                if (z) {
                    return CheckResult.RESULT_OK;
                }
            } else if (z) {
                String cid = checkContext.LIZ;
                Intrinsics.checkNotNullParameter(cid, "cid");
                Iterator it = ((ArrayList) list).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1744240vNj) next).LIZ, cid)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1744240vNj c1744240vNj2 = (C1744240vNj) next;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("top cid not same got ");
                sb2.append(checkContext.LIZ);
                sb2.append(" but expect ");
                sb2.append(c1744240vNj.LIZ);
                sb2.append(" mayBe record paused: ");
                if (c1744240vNj2 != null) {
                    boolValueOf = Boolean.valueOf(c1744240vNj2.LIZLLL);
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                sb2.append(" destroy: ");
                if (c1744240vNj2 != null) {
                    boolValueOf2 = Boolean.valueOf(c1744240vNj2.LIZJ);
                }
                sb2.append(boolValueOf2);
                IMLog.i("IMMessageChecker", StringBuilderCache.release(sb2));
                return CheckResult.RESULT_WARMING;
            }
            return CheckResult.RESULT_CONTINUE;
        }
    }, new InterfaceC1744250vNk() { // from class: X.0vNc
        @Override // X.InterfaceC1744250vNk
        public final String getTag() {
            return "default";
        }

        @Override // X.InterfaceC1744250vNk
        public final CheckResult LIZ(C1744130vNY checkContext, C1744100vNV c1744100vNV) {
            Intrinsics.checkNotNullParameter(checkContext, "checkContext");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("found uncover scene cid: ");
            sb.append(checkContext.LIZ);
            sb.append(" msgType: ");
            sb.append(checkContext.LIZIZ);
            sb.append(' ');
            IMLog.i("IMMessageChecker", StringBuilderCache.release(sb));
            if (c1744100vNV == null) {
                return CheckResult.RESULT_UNCOVER;
            }
            return CheckResult.RESULT_LINK_ERROR;
        }
    }});
    public static final C1744260vNl<C1724660us9> LIZIZ = new C1744260vNl<>(20);

    public static StringBuilder LIZIZ(C1744100vNV c1744100vNV) {
        StringBuilder sb = new StringBuilder();
        if (c1744100vNV == null) {
            return sb;
        }
        sb.append(c1744100vNV);
        Iterator it = ((ArrayList) c1744100vNV.LJI).iterator();
        while (it.hasNext()) {
            sb.append((CharSequence) LIZIZ((C1744100vNV) it.next()));
        }
        return sb;
    }

    public static void LIZ(C1744130vNY c1744130vNY, C1744100vNV c1744100vNV) {
        LinkScene linkScene;
        LinkScene linkScene2;
        String str;
        String str2;
        Throwable th;
        String strName;
        String string;
        String str3;
        LinkScene linkScene3;
        String str4;
        C1724620us5 c1724620us5;
        C1724620us5 c1724620us52;
        LinkScene linkScene4;
        Throwable th2;
        String str5;
        String str6;
        LinkScene linkScene5;
        Throwable th3;
        String str7;
        String str8;
        C1724620us5 c1724620us53;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start apply msg check, scene: ");
        String str9 = null;
        if (c1744100vNV != null) {
            linkScene = c1744100vNV.LIZIZ;
        } else {
            linkScene = null;
        }
        sb.append(linkScene);
        IMLog.i("IMMessageChecker", StringBuilderCache.release(sb));
        for (InterfaceC1744250vNk interfaceC1744250vNk : LIZ) {
            int i = C1744230vNi.LIZ[interfaceC1744250vNk.LIZ(c1744130vNY, c1744100vNV).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C1724660us9 c1724660us9 = c1744130vNY.LIZJ;
                            if ((c1724660us9 instanceof C1724620us5) && (c1724620us52 = (C1724620us5) c1724660us9) != null) {
                                Map<String, String> map = c1724620us52.LJJIFFI;
                                if (map != null) {
                                    map.put("send_security_check", ProfileManager.VERSION);
                                }
                                Map<String, String> map2 = c1724620us52.LJJII;
                                if (map2 != null) {
                                    map2.put("send_security_check", ProfileManager.VERSION);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        if (c1744100vNV == null || (linkScene4 = c1744100vNV.LIZIZ) == null) {
                            linkScene4 = LinkScene.UNKNOWN;
                        }
                        String tag = interfaceC1744250vNk.getTag();
                        String str10 = c1744130vNY.LIZ;
                        if (c1744100vNV != null) {
                            th2 = c1744100vNV.LJ;
                        } else {
                            th2 = null;
                        }
                        Integer num = c1744130vNY.LIZIZ;
                        C1724660us9 c1724660us92 = c1744130vNY.LIZJ;
                        if (c1724660us92 != null) {
                            str5 = c1724660us92.LIZ;
                            str6 = c1724660us92.LIZIZ;
                        } else {
                            str5 = null;
                            str6 = null;
                        }
                        ImCheckerReporter.LIZJ(new C1744200vNf(0, linkScene4, th2, tag, str10, num, str5, str6, null, 256));
                    }
                } else {
                    if (c1744100vNV == null || (linkScene5 = c1744100vNV.LIZIZ) == null) {
                        linkScene5 = LinkScene.UNKNOWN;
                    }
                    String tag2 = interfaceC1744250vNk.getTag();
                    if (c1744100vNV != null) {
                        th3 = c1744100vNV.LJ;
                    } else {
                        th3 = null;
                    }
                    String str11 = c1744130vNY.LIZ;
                    Integer num2 = c1744130vNY.LIZIZ;
                    C1724660us9 c1724660us93 = c1744130vNY.LIZJ;
                    if (c1724660us93 != null) {
                        str7 = c1724660us93.LIZ;
                        str8 = c1724660us93.LIZIZ;
                    } else {
                        str7 = null;
                        str8 = null;
                    }
                    C1744200vNf c1744200vNf = new C1744200vNf(0, linkScene5, th3, tag2, str11, num2, str7, str8, null, 256);
                    if (ImAbSendMessageCheckExperimentConfig.LIZ().LJ() != 0.0d && Random.Default.nextDouble(0.0d, 1.0d) < ImAbSendMessageCheckExperimentConfig.LIZ().LJ()) {
                        C1866710yZG.LJFF("im_send_msg_check_uncover", ImCheckerReporter.LIZ(c1744200vNf));
                    }
                    C1724660us9 c1724660us94 = c1744130vNY.LIZJ;
                    if (c1724660us94 instanceof C1724620us5) {
                        c1724620us53 = (C1724620us5) c1724660us94;
                    } else {
                        c1724620us53 = null;
                    }
                    if (c1724620us53 != null) {
                        Map<String, String> map3 = c1724620us53.LJJIFFI;
                        if (map3 != null) {
                            map3.put("send_security_check", "0");
                        }
                        Map<String, String> map4 = c1724620us53.LJJII;
                        if (map4 != null) {
                            map4.put("send_security_check", "0");
                        }
                    }
                }
            } else {
                C1724660us9 c1724660us95 = c1744130vNY.LIZJ;
                if ((c1724660us95 instanceof C1724620us5) && (c1724620us5 = (C1724620us5) c1724660us95) != null) {
                    Map<String, String> map5 = c1724620us5.LJJIFFI;
                    if (map5 != null) {
                        map5.put("send_security_check", ProfileManager.VERSION);
                    }
                    Map<String, String> map6 = c1724620us5.LJJII;
                    if (map6 != null) {
                        map6.put("send_security_check", ProfileManager.VERSION);
                    }
                }
                if (c1744100vNV == null || (linkScene2 = c1744100vNV.LIZIZ) == null) {
                    linkScene2 = LinkScene.UNKNOWN;
                }
                String tag3 = interfaceC1744250vNk.getTag();
                String str12 = c1744130vNY.LIZ;
                Integer num3 = c1744130vNY.LIZIZ;
                C1724660us9 c1724660us96 = c1744130vNY.LIZJ;
                if (c1724660us96 != null) {
                    str = c1724660us96.LIZ;
                    str2 = c1724660us96.LIZIZ;
                } else {
                    str = null;
                    str2 = null;
                }
                if (c1744100vNV != null) {
                    th = c1744100vNV.LJ;
                } else {
                    th = null;
                }
                C1744200vNf c1744200vNf2 = new C1744200vNf(0, linkScene2, th, tag3, str12, num3, str, str2, null, 256);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", String.valueOf(0));
                if (linkScene2 != null) {
                    strName = linkScene2.name();
                } else {
                    strName = null;
                }
                linkedHashMap.put(Scene.SCENE_SERVICE, strName);
                linkedHashMap.put("stack_name", ImCheckerReporter.LIZIZ(c1744200vNf2.LIZJ));
                linkedHashMap.put("checker", c1744200vNf2.LIZLLL);
                linkedHashMap.put("cid", c1744200vNf2.LJ);
                linkedHashMap.put("enter_from", c1744200vNf2.LJI);
                linkedHashMap.put("enter_method", c1744200vNf2.LJII);
                Integer num4 = c1744200vNf2.LJFF;
                if (num4 != null) {
                    string = num4.toString();
                } else {
                    string = null;
                }
                linkedHashMap.put("msgType", string);
                C1744240vNj c1744240vNj = (C1744240vNj) CollectionsKt___CollectionsKt.firstOrNull((List) C1744220vNh.LIZ);
                if (c1744240vNj != null) {
                    str3 = c1744240vNj.LIZ;
                } else {
                    str3 = null;
                }
                linkedHashMap.put("top_room", str3);
                linkedHashMap.put("link_keys", c1744200vNf2.LJIIIIZZ);
                C1866710yZG.LJFF("im_send_msg_check_report", linkedHashMap);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("msg check fail, target ");
                sb2.append(c1744130vNY.LIZ);
                sb2.append(" scene: ");
                if (c1744100vNV != null) {
                    linkScene3 = c1744100vNV.LIZIZ;
                } else {
                    linkScene3 = null;
                }
                sb2.append(linkScene3);
                sb2.append(" handle by ");
                sb2.append(interfaceC1744250vNk.getTag());
                sb2.append("enter_from: ");
                C1724660us9 c1724660us97 = c1744130vNY.LIZJ;
                if (c1724660us97 != null) {
                    str4 = c1724660us97.LIZ;
                } else {
                    str4 = null;
                }
                sb2.append(str4);
                sb2.append(" enter_method: ");
                C1724660us9 c1724660us98 = c1744130vNY.LIZJ;
                if (c1724660us98 != null) {
                    str9 = c1724660us98.LIZIZ;
                }
                sb2.append(str9);
                sb2.append("msg type ");
                sb2.append(c1744130vNY.LIZIZ);
                IMLog.i("IMMessageChecker", StringBuilderCache.release(sb2));
                StringBuilder sbLIZIZ = LIZIZ(c1744100vNV);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("dump link ");
                sb3.append((Object) sbLIZIZ);
                IMLog.i("IMMessageChecker", StringBuilderCache.release(sb3));
                return;
            }
        }
    }
}
