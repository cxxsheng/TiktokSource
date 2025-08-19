package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livelite.network.IHostNetwork;
import com.bytedance.android.livelite.network.ILiveApi;
import com.bytedance.android.livelite.network.NameValuePair;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BEE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BEE implements InterfaceC280620AsT {
    @Override // X.InterfaceC280620AsT
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC280620AsT
    public final void LJ() {
    }

    @Override // X.InterfaceC280620AsT
    public final void LJFF() {
    }

    @Override // X.InterfaceC280620AsT
    public final void enableSlideUpDown() {
    }

    @Override // X.InterfaceC280620AsT
    public final void getALog() {
    }

    @Override // X.InterfaceC280620AsT
    public final void hostUserIdentifier() {
    }

    @Override // X.InterfaceC280620AsT
    public final void isUseSurfaceView() {
    }

    @Override // X.InterfaceC280620AsT
    public final void showProgressDelay() {
    }

    @Override // X.InterfaceC280620AsT
    public final void totalProgressLengthInMillis() {
    }

    @Override // X.InterfaceC280620AsT
    public final void isLocalTestChannel() {
    }

    @Override // X.InterfaceC280620AsT
    public final int appId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // X.InterfaceC280620AsT
    public final String appName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // X.InterfaceC280620AsT
    public final Context applicationContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HOH] */
    @Override // X.InterfaceC280620AsT
    public final C0HOH getHostNetwork() {
        return new IHostNetwork() { // from class: X.0HOH
            public final ILiveApi LIZ;

            @Override // com.bytedance.android.livelite.network.IHostNetwork
            public final String getHostDomain() {
                return "webcast-open.douyin.com";
            }

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append("webcast-open.douyin.com");
                this.LIZ = (ILiveApi) RetrofitUtils.createSsService(StringBuilderCache.release(sb), ILiveApi.class);
            }

            public static List LIZ(List list) {
                ArrayList arrayList = new ArrayList();
                if (list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        NameValuePair nameValuePair = (NameValuePair) it.next();
                        arrayList.add(new Header(nameValuePair.getName(), nameValuePair.getValue()));
                    }
                }
                return arrayList;
            }

            @Override // com.bytedance.android.livelite.network.IHostNetwork
            public final C0HOJ<Object> get(String str, List<NameValuePair> list) {
                return new C0HOI(this.LIZ.get(str, LIZ(list)));
            }

            @Override // com.bytedance.android.livelite.network.IHostNetwork
            public final C0HOJ<Object> get(String str, List<NameValuePair> list, Boolean bool) {
                return new C0HOI(this.LIZ.get(str, LIZ(list)));
            }

            @Override // com.bytedance.android.livelite.network.IHostNetwork
            public final C0HOJ<Object> post(String str, List<NameValuePair> list, String str2, byte[] bArr) {
                return new C0HOI(this.LIZ.post(str, new TypedByteArray(str2, bArr, new String[0]), LIZ(list)));
            }

            @Override // com.bytedance.android.livelite.network.IHostNetwork
            public final C0HOJ<Object> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool) {
                return new C0HOI(this.LIZ.post(str, new TypedByteArray(str2, bArr, new String[0]), LIZ(list)));
            }
        };
    }

    public C0BEE() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "LiveLiteDependImpl_<init>_mainHandler");
    }

    @Override // X.InterfaceC280620AsT
    public final boolean LJI(Context context, String uri) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LiveOuterService.LLLLLLIL().getLive().handleSchema(context, Uri.parse(uri));
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            boolValueOf = Boolean.valueOf(liveService.handleSchema(context, Uri.parse(uri)));
        } else {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    @Override // X.InterfaceC280620AsT
    public final void startLive(Context context, long j, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LivePlayActivity.L4(j, bundle, context);
    }
}
