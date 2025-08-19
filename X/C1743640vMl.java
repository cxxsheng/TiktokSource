package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.setting.IMShareSendMsgMobRevertSetting;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743640vMl extends MonitorPipeLine<C579520MhP<BaseContent>, C579520MhP<BaseContent>> {
    public static final C1743640vMl LIZ = new C1743640vMl();

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final String LIZIZ() {
        return "apply_send_message";
    }

    public static void LJFF(C1847130y3g c1847130y3g) {
        Map<String, String> mapLIZLLL = IImShareServiceKt.LIZLLL(c1847130y3g.LIZJ);
        if (mapLIZLLL == null) {
            return;
        }
        for (Map.Entry<String, String> entry : mapLIZLLL.entrySet()) {
            C1724620us5 c1724620us5 = c1847130y3g.LIZ;
            String key = entry.getKey();
            String value = entry.getValue();
            c1724620us5.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            c1724620us5.LJIILIIL.put(key, value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01c2  */
    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<X.C579520MhP<com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>> LIZLLL(X.C579520MhP<com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r29, X.C1847130y3g r30) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1743640vMl.LIZLLL(java.lang.Object, X.0y3g):io.reactivex.Observable");
    }

    public static C1724620us5 LJI(C1847130y3g shareContext, IMContact contact, SharePackage sharePackage) {
        Map linkedHashMap;
        String string;
        String string2;
        String string3;
        String string4;
        Map linkedHashMap2;
        String string5;
        String string6;
        String string7;
        String string8;
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        boolean zBooleanValue = ((Boolean) IMShareSendMsgMobRevertSetting.LIZ.getValue()).booleanValue();
        String str = ProfileManager.VERSION;
        Object obj = "";
        if (!zBooleanValue) {
            C1724620us5 c1724620us5 = shareContext.LIZ;
            C1724620us5 c1724620us52 = new C1724620us5();
            if (c1724620us5 != null) {
                c1724620us52.LIZ = c1724620us5.LIZ;
                c1724620us52.LIZIZ = c1724620us5.LIZIZ;
                c1724620us52.LIZJ = c1724620us5.LIZJ;
                c1724620us52.LIZLLL = c1724620us5.LIZLLL;
                c1724620us52.LJ = c1724620us5.LJ;
                c1724620us52.LJFF = c1724620us5.LJFF;
                c1724620us52.LJI = c1724620us5.LJI;
                c1724620us52.LJII = c1724620us5.LJII;
                c1724620us52.LJIIIIZZ = c1724620us5.LJIIIIZZ;
                c1724620us52.LJIIIZ = c1724620us5.LJIIIZ;
                c1724620us52.LJIIJ = c1724620us5.LJIIJ;
                c1724620us52.LJIIJJI.putAll(c1724620us5.LJIIJJI);
                c1724620us52.LJIIL = c1724620us5.LJIIL;
                c1724620us52.LJIILIIL.putAll(c1724620us5.LJIILIIL);
            }
            if ((c1724620us5 instanceof C1724620us5) && c1724620us5 != null) {
                List<String> list = c1724620us5.LJIILJJIL;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    c1724620us52.LJIILJJIL = arrayList;
                }
                c1724620us52.LJIILL = c1724620us5.LJIILL;
                c1724620us52.LJIILLIIL = c1724620us5.LJIILLIIL;
                c1724620us52.LJIIZILJ = c1724620us5.LJIIZILJ;
                c1724620us52.LJIJ = c1724620us5.LJIJ;
                Map<String, String> map = c1724620us5.LJIJI;
                if (map != null) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.putAll(map);
                    c1724620us52.LJIJI = linkedHashMap3;
                }
                c1724620us52.LJIJJ = c1724620us5.LJIJJ;
                c1724620us52.LJIJJLI = c1724620us5.LJIJJLI;
                c1724620us52.LJJ = c1724620us5.LJJ;
                c1724620us52.LJJI = c1724620us5.LJJI;
                Map<String, String> map2 = c1724620us5.LJJIFFI;
                if (map2 != null) {
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    linkedHashMap4.putAll(map2);
                    c1724620us52.LJJIFFI = linkedHashMap4;
                }
                Map<String, String> map3 = c1724620us5.LJJII;
                if (map3 != null) {
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    linkedHashMap5.putAll(map3);
                    c1724620us52.LJJII = linkedHashMap5;
                }
                c1724620us52.LJJIII = c1724620us5.LJJIII;
                c1724620us52.LJJIIJ = c1724620us5.LJJIIJ;
                c1724620us52.LJJIIJZLJL = c1724620us5.LJJIIJZLJL;
                c1724620us52.LJJIIZ = c1724620us5.LJJIIZ;
                c1724620us52.LJJIIZI = c1724620us5.LJJIIZI;
                c1724620us52.LJJIJ = c1724620us5.LJJIJ;
                c1724620us52.LJJIJIIJI = c1724620us5.LJJIJIIJI;
                c1724620us52.LJJIJIIJIL = c1724620us5.LJJIJIIJIL;
                c1724620us52.LJJIJIL = c1724620us5.LJJIJIL;
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            boolean z = C00F0.LIZ;
            if (z) {
                Object extra = contact.getExtra("insert_type");
                if (extra != null && (string8 = extra.toString()) != null) {
                    linkedHashMap6.put("insert_type", string8);
                }
                Object extra2 = contact.getExtra("3_sides_prob");
                if (extra2 != null && (string7 = extra2.toString()) != null) {
                    linkedHashMap6.put("3_sides_prob", string7);
                }
            }
            String string9 = sharePackage.getExtras().getString("comment_id");
            if (string9 == null) {
                string9 = "";
            }
            linkedHashMap6.put("comment_id", string9);
            String string10 = sharePackage.getExtras().getString("author_id");
            if (string10 == null) {
                string10 = "";
            }
            linkedHashMap6.put("author_id", string10);
            Serializable serializable = sharePackage.getExtras().getSerializable("comment_mob_params");
            if (!(serializable instanceof Map) || (linkedHashMap2 = (Map) serializable) == null) {
                linkedHashMap2 = new LinkedHashMap();
            }
            linkedHashMap6.putAll(linkedHashMap2);
            if (c1724620us52.LJJIFFI == null) {
                c1724620us52.LJJIFFI = new LinkedHashMap();
            }
            Map<String, String> map4 = c1724620us52.LJJIFFI;
            if (map4 != null) {
                map4.putAll(linkedHashMap6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            ImSharePanelPopoverHelper.LIZ.getClass();
            if (!ImSharePanelPopoverHelper.LIZJ(contact)) {
                str = "0";
            }
            linkedHashMap7.put("is_panel_deleted", str);
            if (z) {
                Object extra3 = contact.getExtra("insert_type");
                if (extra3 != null && (string6 = extra3.toString()) != null) {
                    linkedHashMap7.put("insert_type", string6);
                }
                Object extra4 = contact.getExtra("3_sides_prob");
                if (extra4 != null && (string5 = extra4.toString()) != null) {
                    linkedHashMap7.put("3_sides_prob", string5);
                }
            }
            Object extra5 = contact.getExtra("filter_type");
            if ((extra5 instanceof String) && extra5 != null) {
                obj = extra5;
            }
            linkedHashMap7.put("filter_type", obj);
            if (c1724620us52.LJJII == null) {
                c1724620us52.LJJII = new LinkedHashMap();
            }
            Map<String, String> map5 = c1724620us52.LJJII;
            if (map5 != null) {
                map5.putAll(linkedHashMap7);
            }
            return c1724620us52;
        }
        C1724620us5 c1724620us53 = shareContext.LIZ;
        Map linkedHashMap8 = c1724620us53.LJJII;
        if (linkedHashMap8 == null) {
            linkedHashMap8 = new LinkedHashMap();
        }
        ImSharePanelPopoverHelper.LIZ.getClass();
        if (!ImSharePanelPopoverHelper.LIZJ(contact)) {
            str = "0";
        }
        linkedHashMap8.put("is_panel_deleted", str);
        boolean z2 = C00F0.LIZ;
        if (z2) {
            Object extra6 = contact.getExtra("insert_type");
            if (extra6 != null && (string4 = extra6.toString()) != null) {
                linkedHashMap8.put("insert_type", string4);
            }
            Object extra7 = contact.getExtra("3_sides_prob");
            if (extra7 != null && (string3 = extra7.toString()) != null) {
                linkedHashMap8.put("3_sides_prob", string3);
            }
        }
        Object extra8 = contact.getExtra("filter_type");
        if (!(extra8 instanceof String) || extra8 == null) {
            extra8 = "";
        }
        linkedHashMap8.put("filter_type", extra8);
        Map linkedHashMap9 = c1724620us53.LJJIFFI;
        if (linkedHashMap9 == null) {
            linkedHashMap9 = new LinkedHashMap();
        }
        if (z2) {
            Object extra9 = contact.getExtra("insert_type");
            if (extra9 != null && (string2 = extra9.toString()) != null) {
                linkedHashMap9.put("insert_type", string2);
            }
            Object extra10 = contact.getExtra("3_sides_prob");
            if (extra10 != null && (string = extra10.toString()) != null) {
                linkedHashMap9.put("3_sides_prob", string);
            }
        }
        String string11 = sharePackage.getExtras().getString("comment_id");
        if (string11 == null) {
            string11 = "";
        }
        linkedHashMap9.put("comment_id", string11);
        String string12 = sharePackage.getExtras().getString("author_id");
        if (string12 != null) {
            obj = string12;
        }
        linkedHashMap9.put("author_id", obj);
        Serializable serializable2 = sharePackage.getExtras().getSerializable("comment_mob_params");
        if (!(serializable2 instanceof Map) || (linkedHashMap = (Map) serializable2) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap9.putAll(linkedHashMap);
        return c1724620us53;
    }

    public static Observable LJ(BaseContent baseContent, List callback, SharePackage sharePackage, List contactList, C1847130y3g shareContext, C579520MhP input) {
        Intrinsics.checkNotNullParameter(baseContent, "baseContent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Intrinsics.checkNotNullParameter(input, "input");
        if (!baseContent.isValid()) {
            Iterator it = callback.iterator();
            while (it.hasNext()) {
                ((IImShareCallback) it.next()).onShareFailedWithUser(sharePackage, contactList, null);
            }
            return Observable.error(new RuntimeException("baseContent not valid"));
        }
        LJFF(shareContext);
        Iterator<T> it2 = input.LIZLLL.iterator();
        while (it2.hasNext()) {
            if (!((BaseContent) it2.next()).isValid()) {
                Iterator it3 = callback.iterator();
                while (it3.hasNext()) {
                    ((IImShareCallback) it3.next()).onShareFailedWithUser(sharePackage, contactList, null);
                }
                return Observable.error(new RuntimeException("append not valid"));
            }
        }
        return null;
    }
}
