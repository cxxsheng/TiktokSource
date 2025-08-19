package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.widget.preload.DesktopIconLivePreloadFixConfig;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabV2RevisitOperateFrequencySetting;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0aGJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932400aGJ implements InterfaceC932420aGL {
    public static final C932400aGJ LIZ = new C932400aGJ();
    public static final List<InterfaceC932420aGL> LIZIZ;

    @Override // X.InterfaceC932420aGL
    public final void enable() {
    }

    @Override // X.InterfaceC932420aGL
    public final void LIZIZ() {
        List<InterfaceC932420aGL> list = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ((InterfaceC932420aGL) next).enable();
            arrayList.add(next);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC932420aGL) it2.next()).LIZIZ();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGO
            public final boolean LIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ().LIZ();

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
                String str = C932460aGP.LIZ;
                C932460aGP.LIZ = "";
                C932460aGP.LIZIZ = "";
                C932460aGP.LIZJ = "";
                C932460aGP.LJ = null;
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                String string;
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (bundle == null || (string = bundle.getString("live_tab_enter_method", "")) == null) {
                    string = "";
                }
                if (!Intrinsics.areEqual(string, "click") && !Intrinsics.areEqual(string, "slide") && !Intrinsics.areEqual(string, "")) {
                    return;
                }
                HashMap<String, String> map = extra.LIZ;
                boolean z = true;
                if (C932460aGP.LIZ.length() > 0 || C932460aGP.LIZJ.length() > 0) {
                    C932460aGP.LIZLLL = true;
                }
                String str = C932460aGP.LIZ;
                String str2 = C932460aGP.LIZIZ;
                if (str.length() > 0) {
                    map.put("insert_room_id_str", str);
                    if (str2.length() <= 0) {
                        z = false;
                    }
                    if (z) {
                        map.put("insert_type", str2);
                    } else if (this.LIZ) {
                        map.put("insert_type", "202");
                    }
                }
                map.put("ack_type", C932460aGP.LIZJ);
            }
        });
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGM
            public final boolean LIZ = LiveTabV2RevisitOperateFrequencySetting.LIZ().LIZ();

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
                C932440aGN.LIZ = "";
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (((Boolean) DesktopIconLivePreloadFixConfig.LIZ.getValue()).booleanValue()) {
                    HashMap<String, String> map = extra.LIZ;
                    String str = C932440aGN.LIZ;
                    if (str.length() > 0) {
                        map.put("insert_room_id_str", str);
                        map.put("insert_type", "201");
                        return;
                    }
                    return;
                }
                if (bundle != null) {
                    String string = bundle.getString("insert_room_id_str");
                    bundle.getString("insert_type");
                    if (string != null && string.length() != 0) {
                        extra.LIZ.put("insert_room_id_str", string);
                        if (this.LIZ) {
                            extra.LIZ.put("insert_type", "201");
                        }
                    }
                }
            }
        });
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGK
            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (bundle != null) {
                    string = bundle.getString("insert_room_id_str");
                } else {
                    string = null;
                }
                if (bundle == null || (string2 = bundle.getString("insert_type")) == null) {
                    string2 = "";
                }
                if (string != null && string.length() != 0) {
                    HashMap<String, String> map = extra.LIZ;
                    map.put("insert_room_id_str", string);
                    map.put("insert_type", string2);
                }
            }
        });
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGG
            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                String string;
                Map<? extends String, ? extends String> mapEmptyMap;
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (bundle != null && (string = bundle.getString("live_channel_force_insert_params")) != null && string.length() > 0) {
                    try {
                        mapEmptyMap = C399901aE.LIZ(new JSONObject(string));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.rep.int2.liv688", "oint", "java/lang/Exception", ProfileManager.VERSION);
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    extra.LIZ.putAll(mapEmptyMap);
                }
            }
        });
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGH
            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                String string;
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (bundle == null || (string = bundle.getString("insert_anchor_ids")) == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    extra.LIZ.put("insert_anchor_ids", string);
                }
            }
        });
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGI
            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                String string;
                Intrinsics.checkNotNullParameter(extra, "extra");
                String str = "";
                if (bundle != null && (string = bundle.getString("live_tab_enter_method", "")) != null) {
                    str = string;
                }
                HashMap<String, String> map = extra.LIZ;
                if (!StringsKt__StringsKt.isBlank(str)) {
                    map.put("live_tab_enter_method", str);
                }
            }
        });
        arrayList.add(new InterfaceC932420aGL() { // from class: X.0aGE
            @Override // X.InterfaceC932420aGL
            public final void LIZIZ() {
                C932230aG2.LIZ = null;
            }

            @Override // X.InterfaceC932420aGL
            public final void enable() {
            }

            @Override // X.InterfaceC932420aGL
            public final void LIZ(C778310UYg extra, Bundle bundle) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                HashMap<String, String> map = extra.LIZ;
                C932360aGF c932360aGF = C932230aG2.LIZ;
                if (c932360aGF != null) {
                    map.put("tablive_drawer_guide_entrance_type", String.valueOf(c932360aGF.LIZIZ));
                    map.put("tablive_entrance_room_id", String.valueOf(c932360aGF.LIZ));
                    map.put("tablive_entrance_anchor_id", c932360aGF.LIZJ);
                    map.put("short_topic_id", String.valueOf(c932360aGF.LIZLLL));
                    String str = c932360aGF.LJ;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    map.put("short_topic_content", str);
                    map.put("topic_id", String.valueOf(c932360aGF.LJFF));
                    String str3 = c932360aGF.LJI;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    map.put("topic_content", str2);
                }
            }
        });
    }

    public static void LIZJ(RefreshMethod refreshMethod, Bundle bundle) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        if (refreshMethod == RefreshMethod.REFRESH_AUTO) {
            if (bundle != null && !bundle.containsKey("live_tab_enter_method")) {
                bundle.putString("live_tab_enter_method", C932210aG0.LJ);
                return;
            }
            return;
        }
        if (bundle == null || bundle.containsKey("live_tab_enter_method")) {
            return;
        }
        bundle.putString("live_tab_enter_method", C932210aG0.LJII);
    }

    @Override // X.InterfaceC932420aGL
    public final void LIZ(C778310UYg extra, Bundle bundle) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        List<InterfaceC932420aGL> list = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ((InterfaceC932420aGL) next).enable();
            arrayList.add(next);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC932420aGL) it2.next()).LIZ(extra, bundle);
        }
    }
}
