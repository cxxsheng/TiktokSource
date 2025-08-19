package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.utils.MapTypeAdapter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194878116b implements InterfaceC2240921CgZ<NoticeResponse> {
    @Override // X.InterfaceC2240921CgZ
    public final void onError(int i) {
    }

    @Override // X.InterfaceC2240921CgZ
    public final Object LIZ(int i, Object obj, String str) {
        NoticeResponse response = (NoticeResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TZ
        }.getType(), new MapTypeAdapter());
        Gson gsonCreate = gsonBuilder.create();
        List<BaseNotice> list = response.items;
        if (list != null) {
            for (BaseNotice baseNotice : list) {
                C2240441Cfn c2240441Cfn = baseNotice.disableInfo;
                if (c2240441Cfn != null) {
                    try {
                        baseNotice.disableKeysMap = (Map) gsonCreate.fromJson(c2240441Cfn.LIZ(), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TY
                        }.getType());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.q.rep.dat3.pro13.cha53", "pr", "java/lang/Exception", ProfileManager.VERSION);
                        baseNotice.disableKeysMap = null;
                    }
                }
            }
        }
        return response;
    }
}
