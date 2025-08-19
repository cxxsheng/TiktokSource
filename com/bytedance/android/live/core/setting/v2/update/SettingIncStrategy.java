package com.bytedance.android.live.core.setting.v2.update;

import X.C937090aNs;
import X.C937100aNt;
import X.C937280aOB;
import X.C937730aOu;
import X.C937760aOx;
import X.C937770aOy;
import X.C937820aP3;
import X.C937850aP6;
import X.C937870aP8;
import X.InterfaceC937890aPA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class SettingIncStrategy {
    public static final C937760aOx LIZ = new C937760aOx();
    public static final List<InterfaceC937890aPA> LIZIZ = new ArrayList();
    public static volatile boolean LIZJ;

    public enum IncScene {
        COLD_LAUNCH,
        FRONTIER,
        STICK,
        OBJECT
    }

    public static void LIZ(InterfaceC937890aPA updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        ArrayList arrayList = (ArrayList) LIZIZ;
        if (!arrayList.contains(updateListener)) {
            arrayList.add(updateListener);
        }
    }

    public static boolean LIZIZ(IncScene scene, JsonObject jsonObject, JsonObject jsonObject2) {
        String asString;
        String str;
        JsonElement jsonElement;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("///...............................开始更新数据, scene = ");
            sb.append(scene.name());
            sb.append(": ......................///");
            C937280aOB.LIZLLL("_MAIN", StringBuilderCache.release(sb));
            C937280aOB.LJ("incUpdate");
            C937760aOx c937760aOx = LIZ;
            C937730aOu c937730aOu = c937760aOx.LIZ.LIZ;
            c937730aOu.getClass();
            if (C937100aNt.LIZJ.LJFF) {
                c937730aOu.LJIIJJI = true;
            }
            int i = C937850aP6.LIZ[scene.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    zLIZ = false;
                } else {
                    zLIZ = new C937870aP8(new C937770aOy() { // from class: X.0aP1
                        @Override // X.C937770aOy
                        public final void LIZIZ(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                            String string;
                            Integer numValueOf;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("添加数据为：");
                            if (map2 != null) {
                                string = map2.toString();
                            } else {
                                string = null;
                            }
                            sb2.append(string);
                            sb2.append("，删除数据长度为：");
                            if (map != null) {
                                numValueOf = Integer.valueOf(map.size());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            String msg = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!StringsKt__StringsKt.contains$default((CharSequence) msg, (CharSequence) "keva_remote_config_setting_keys", false, 2, (Object) null)) {
                                if (!Intrinsics.areEqual("_MAIN", "_VALUE") || C937100aNt.LIZIZ) {
                                    C937090aNs.LIZJ("SettingReportMonitor", msg);
                                }
                            }
                        }

                        @Override // X.C937770aOy
                        public final void LIZJ(boolean z, boolean z2, Map<String, ? extends Object> deleteMap, Map<String, ? extends Object> updateOrAdd) {
                            String str2;
                            Intrinsics.checkNotNullParameter(deleteMap, "deleteMap");
                            Intrinsics.checkNotNullParameter(updateOrAdd, "updateOrAdd");
                            int i2 = !z ? 1 : 0;
                            if (z2) {
                                str2 = "full";
                            } else {
                                str2 = "incr";
                            }
                            C937820aP3.LIZ(i2, str2, "frontier", C937280aOB.LIZIZ(), updateOrAdd.size(), deleteMap.size(), "update数据");
                        }
                    }).LIZ.LIZ(jsonObject, jsonObject2);
                }
            } else {
                zLIZ = new C937870aP8(new C937770aOy()).LIZ.LIZ(jsonObject, jsonObject2);
            }
            LIZJ = true;
            c937760aOx.LIZJ(c937760aOx.LIZ.LIZ.LJ());
            Iterator it = ((ArrayList) LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC937890aPA) it.next()).onSuccess();
            }
            C937280aOB.LIZ("incUpdate");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("///...............................更新数据结束, 结果为: ");
            sb2.append(zLIZ);
            sb2.append(".............................................///");
            C937280aOB.LIZLLL("_MAIN", StringBuilderCache.release(sb2));
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.upd.SettingIncStrategy", "incUpdate", "java/lang/Exception", ProfileManager.VERSION);
            C937090aNs.LIZ("SettingReportMonitor_MAIN", e);
            if (jsonObject2 != null && (jsonElement = jsonObject2.get("setting_update_mode")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            String str2 = "full";
            if (!Intrinsics.areEqual(asString, "full")) {
                str2 = "incr";
            }
            if (scene == IncScene.COLD_LAUNCH) {
                str = "clod";
            } else {
                str = "frontier";
            }
            C937820aP3.LIZ(1, str2, str, null, -1, -1, e.getMessage());
            return false;
        }
    }
}
