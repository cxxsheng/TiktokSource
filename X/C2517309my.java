package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi_IMainEpisodeInfoResponseDataExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2517309my {
    public static final /* synthetic */ C2517309my LIZ = new C2517309my();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    static {
        C21247917yk c21247917yk = new C21247917yk("lvideo_item_id", 3, C0A2Z.LIZJ, null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReplayInfoApi_IMainEpisodeInfoResponseDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.EpisodeInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{ReplayInfoApi.IEpisodeInfoResponseData.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(ReplayInfoApi_IMainEpisodeInfoResponseDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
