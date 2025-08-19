package X;

import android.net.Uri;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.net.HttpType;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.15xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20732215xl<T> {
    public static final CommonApi LJII = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CommonApi.class);
    public InterfaceC20732315xm<T> LIZ;
    public final String LIZIZ;
    public final HttpType LIZJ;
    public final List<C2376871HuM> LIZLLL;
    public final Class<T> LJ;
    public final String LJFF;
    public boolean LJI;

    public C20732215xl() {
        throw null;
    }

    public C20732215xl(HttpType httpType, Class cls, String str, String str2, List list) {
        this.LJI = true;
        this.LIZIZ = str;
        this.LIZJ = httpType;
        this.LIZLLL = list;
        this.LJ = cls;
        this.LJFF = str2;
    }

    public static Object LIZ(HttpType httpType, Class cls, String str, String str2, List list) {
        HashMap map = new HashMap();
        if (!CollectionUtils.isEmpty(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2376871HuM c2376871HuM = (C2376871HuM) it.next();
                map.put(c2376871HuM.a, c2376871HuM.b);
            }
        }
        if (httpType == HttpType.POST) {
            Uri uri = Uri.parse(str);
            NetworkCommonParams.LIZ(uri.getPath(), uri.getHost(), map, true);
            String strBody = LJII.doPost(str, map).execute().body();
            if (String.class.equals(cls)) {
                return Api.LJIIIIZZ(strBody, C535690Ksu.LIZ, str2, str);
            }
            return Api.LJIIIIZZ(strBody, new C1221040hlr(cls), str2, str);
        }
        if (httpType == HttpType.GET) {
            String strBody2 = LJII.doGet(str, map).execute().body();
            if (String.class.equals(cls)) {
                return Api.LJIIIIZZ(strBody2, C535690Ksu.LIZ, str2, str);
            }
            return Api.LJIIIIZZ(strBody2, new C1221040hlr(cls), str2, str);
        }
        throw new IllegalStateException("Unsupport http type !");
    }
}
