package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.api.exp.ImSharePanelDataOpt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.selectpanel.MixedLoader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0y0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845230y0c extends AbstractC1845120y0R<C1842260xvp, Object, IMContact> {
    public final C1842260xvp LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xvp] */
    public C1845230y0c(final List list, final String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = new MixedLoader(list, source) { // from class: X.0xvp
            public final List<String> LJIIZILJ;
            public final String LJIJ;
            public final List<String> LJIJI;

            @Override // com.ss.android.ugc.aweme.im.selectpanel.MixedLoader
            public final void LJIIL() throws JSONException {
                List<IMUser> listLJII;
                List<String> list2 = this.LJIIZILJ;
                if (list2 != null && !list2.isEmpty()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ImSharePanelDataOpt.LIZ()) {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                        c0ff8.LIZJ(this.LJIJ);
                        List<String> list3 = this.LJIIZILJ;
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZLLL = list3;
                        listLJII = IMUserRepository.LJIJJ(userRequestParam);
                        if (this.LJIIZILJ.size() != listLJII.size()) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
                            Iterator<T> it = listLJII.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((IMContact) it.next()).getSecUid());
                            }
                            C0FF8 c0ff82 = new C0FF8();
                            c0ff82.LIZ.LJ = "RecMixedLoader-loadShareRecUserInternal-2";
                            c0ff82.LIZIZ(UserRequestParam.Scene.NET);
                            List<String> list4 = this.LJIIZILJ;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : list4) {
                                if (!arrayList.contains(obj)) {
                                    arrayList2.add(obj);
                                }
                            }
                            UserRequestParam userRequestParam2 = c0ff82.LIZ;
                            userRequestParam2.LIZLLL = arrayList2;
                            IMUserRepository.LJIILLIIL(userRequestParam2, null);
                        }
                    } else {
                        C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
                        List<String> list5 = this.LJIIZILJ;
                        c194974119tLJIILLIIL.getClass();
                        listLJII = C194974119t.LJII("RecAndMixedLoader", null, list5);
                        Intrinsics.checkNotNull(listLJII);
                    }
                    if (C1748690vUu.LIZIZ(listLJII)) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : listLJII) {
                            if (!C1839710xri.LJFF((IMContact) obj2)) {
                                arrayList3.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            IMContact iMContact = (IMContact) it2.next();
                            if (!TextUtils.isEmpty(iMContact.getSecUid())) {
                                HashMap<String, Object> mapLJIIJ = LJIIJ();
                                String secUid = iMContact.getSecUid();
                                String str = "";
                                if (secUid == null) {
                                    secUid = "";
                                }
                                mapLJIIJ.put(secUid, iMContact);
                                List<String> list6 = this.LJIJI;
                                String secUid2 = iMContact.getSecUid();
                                if (secUid2 != null) {
                                    str = secUid2;
                                }
                                ((ArrayList) list6).add(str);
                            }
                        }
                    }
                    int size = this.LJIIZILJ.size();
                    int size2 = this.LJIIZILJ.size() - listLJII.size();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("total_count", size);
                    jSONObject.put("not_exist_count", size2);
                    C1866710yZG.LJI("third_share_user_not_exist", jSONObject);
                    IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("zhengbin-test loadShareRecUserInternal cost=");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(source, -1);
                Intrinsics.checkNotNullParameter(source, "source");
                this.LJIIZILJ = list;
                this.LJIJ = source;
                this.LJIJI = new ArrayList();
            }
        };
    }
}
