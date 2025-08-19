package com.bytedance.android.livelite;

import X.C0HOK;
import X.C0HOO;
import X.C280380As5;
import X.C280390As6;
import X.C280610AsS;
import X.C280630AsU;
import X.InterfaceC280400As7;
import X.InterfaceC280600AsR;
import X.InterfaceC280620AsT;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livelite.network.INetworkService;
import com.bytedance.android.livelite.param.LiteRoomActionHandler;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class LiveLiteContextImpl implements InterfaceC280600AsR {
    public static final C280630AsU Companion = new Object() { // from class: X.0AsU
    };
    public final Lazy authAbilityImpl$delegate;
    public final InterfaceC280620AsT depend;
    public final Lazy networkService$delegate;

    @Override // X.InterfaceC280600AsR
    public int appId() {
        return this.depend.appId();
    }

    @Override // X.InterfaceC280600AsR
    public String appName() {
        return this.depend.appName();
    }

    @Override // X.InterfaceC280600AsR
    public Context applicationContext() {
        return this.depend.applicationContext();
    }

    @Override // X.InterfaceC280600AsR
    public boolean enableSlideUpDown() {
        this.depend.enableSlideUpDown();
        return false;
    }

    @Override // X.InterfaceC280600AsR
    public InterfaceC280400As7 getALog() {
        this.depend.getALog();
        return null;
    }

    @Override // X.InterfaceC280600AsR
    public C0HOO getAuthAbility() {
        return getAuthAbilityImpl();
    }

    /* renamed from: getNetworkService, reason: collision with other method in class */
    public INetworkService m302getNetworkService() {
        return getNetworkService();
    }

    @Override // X.InterfaceC280600AsR
    public String hostUserIdentifier() {
        this.depend.hostUserIdentifier();
        return null;
    }

    @Override // X.InterfaceC280600AsR
    public boolean isLocalTestChannel() {
        this.depend.isLocalTestChannel();
        return false;
    }

    @Override // X.InterfaceC280600AsR
    public boolean isUseSurfaceView() {
        this.depend.isUseSurfaceView();
        return false;
    }

    @Override // X.InterfaceC280600AsR
    public long showProgressDelay() {
        this.depend.showProgressDelay();
        return 2000L;
    }

    @Override // X.InterfaceC280600AsR
    public long totalProgressLengthInMillis() {
        this.depend.totalProgressLengthInMillis();
        return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    private final C0HOO getAuthAbilityImpl() {
        return (C0HOO) this.authAbilityImpl$delegate.getValue();
    }

    private final C0HOK getNetworkService() {
        return (C0HOK) this.networkService$delegate.getValue();
    }

    public LiveLiteContextImpl(InterfaceC280620AsT depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.depend = depend;
        this.networkService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 170));
        this.authAbilityImpl$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 169));
    }

    @Override // X.InterfaceC280600AsR
    public Fragment createLiteFragment(Context context, String uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLiteFragment by uri, uri: ");
        sb.append(uri);
        ALogger.LIZJ("LiveLiteContextImpl", StringBuilderCache.release(sb));
        try {
            Uri uri2 = Uri.parse(uri);
            if (LiteRoomActionHandler.canHandle(uri2)) {
                Pair<Long, Bundle> pair = LiteRoomActionHandler.parse(context, uri2);
                if (pair != null) {
                    return C280390As6.LIZ(pair.getFirst().longValue(), uri, pair.getSecond());
                }
                ALogger.LIZ("LiveLiteFragment", "newInstance by uri parse to null");
            } else {
                Intrinsics.checkNotNull(uri2);
                Intrinsics.checkNotNullParameter(uri2, "uri");
                String host = uri2.getHost();
                if (host != null && StringsKt__StringsJVMKt.startsWith$default(host, "webcast_room_draw", false, 2, null)) {
                    LiveLiteFragment liveLiteFragment = new LiveLiteFragment() { // from class: X.0As2
                        public static final /* synthetic */ int D = 0;
                        public Function1<? super Long, Unit> C;

                        @Override // com.bytedance.android.livelite.LiveLiteFragment, X.C280470AsE, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/bytedance/android/livelite/WebcastDrawLiveLiteFragment";
                        }

                        @Override // com.bytedance.android.livelite.LiveLiteFragment, X.C280470AsE, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "WebcastDrawLiveLiteFragment";
                        }

                        /* JADX WARN: Type inference failed for: r1v7, types: [X.0As3] */
                        @Override // com.bytedance.android.livelite.LiveLiteFragment
                        public final void wV(Function1<? super Long, Unit> onSuccess) {
                            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                            this.C = onSuccess;
                            FragmentActivity activity = getActivity();
                            if (activity == null) {
                                return;
                            }
                            Bundle arguments = getArguments();
                            if (arguments == null) {
                                arguments = new Bundle();
                            }
                            try {
                                Uri uri3 = Uri.parse(arguments.getString("LiveLiteFragment_origin_url", null));
                                String host2 = uri3.getHost();
                                if (host2 != null && StringsKt__StringsJVMKt.startsWith$default(host2, "webcast_room_draw", false, 2, null)) {
                                    Intrinsics.checkNotNull(uri3);
                                    final WeakReference weakReference = new WeakReference(this);
                                    C279170Aq8.LIZ(activity, uri3, new Object(weakReference) { // from class: X.0As3
                                        {
                                            Intrinsics.checkNotNullParameter(weakReference, "fragmentRef");
                                        }
                                    });
                                    return;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("host not match: ");
                                sb2.append(host2);
                                ALogger.LIZ("WebcastDrawLiveLiteFragment", StringBuilderCache.release(sb2));
                                C0BUO.LIZ(activity, activity.getString(R.string.__res_0x7f119feb), 0);
                                FragmentActivity activity2 = getActivity();
                                if (activity2 != null) {
                                    activity2.finish();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.liv12.web37", "fetinroid", "java/lang/Throwable", ProfileManager.VERSION);
                                ALogger.LIZIZ().e("WebcastDrawLiveLiteFragment", "fetchInitRoomId", th);
                                C0BUO.LIZ(activity, activity.getString(R.string.__res_0x7f119feb), 0);
                                FragmentActivity activity3 = getActivity();
                                if (activity3 != null) {
                                    activity3.finish();
                                }
                            }
                        }

                        @Override // com.bytedance.android.livelite.LiveLiteFragment
                        public final boolean vV(long j, Bundle baseBundle, Bundle extraBundle) {
                            String string;
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
                            Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
                            Context context2 = getContext();
                            if (context2 == null) {
                                return false;
                            }
                            Bundle arguments = getArguments();
                            if (arguments == null) {
                                arguments = new Bundle();
                            }
                            Bundle bundle = arguments.getBundle("LiveLiteFragment_origin_bundle");
                            long j2 = arguments.getLong("LiveLiteFragment_room_id", -1L);
                            Bundle bundle2 = new Bundle();
                            if (bundle != null && j2 == j) {
                                bundle2.putAll(bundle);
                            }
                            bundle2.putAll(baseBundle);
                            bundle2.putAll(extraBundle);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("startLive with roomId: ");
                            sb2.append(j);
                            ALogger.LIZJ("WebcastDrawLiveLiteFragment", StringBuilderCache.release(sb2));
                            Bundle arguments2 = getArguments();
                            Object obj = null;
                            if (arguments2 != null) {
                                string = arguments2.getString("LiveLiteFragment_origin_url");
                            } else {
                                string = null;
                            }
                            if (string != null && string.length() != 0) {
                                try {
                                    objCreateFailure = Uri.parse(string).getQueryParameter("ecom_live_params");
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.liv12.web37", "apeclivp", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                    obj = objCreateFailure;
                                }
                                String str = (String) obj;
                                if (str != null && str.length() != 0) {
                                    bundle2.putString("ecom_live_params", str);
                                }
                            }
                            C280950At0.LIZ().startLiveByBundle(context2, j, bundle2);
                            return true;
                        }
                    };
                    Bundle bundle = new Bundle();
                    bundle.putString("LiveLiteFragment_origin_url", uri);
                    liveLiteFragment.setArguments(bundle);
                    return liveLiteFragment;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv12.liv563", "neins1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.LIZIZ().e("LiveLiteFragment", "newInstance catch throwable", th);
        }
        return new C280380As5();
    }

    @Override // X.InterfaceC280600AsR
    public void startLiveByBundle(Context context, long j, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.depend.startLive(context, j, bundle);
    }

    @Override // X.InterfaceC280600AsR
    public Fragment createLiteFragment(Context context, long j, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createLiteFragment by bundle, roomId: ");
        sb.append(j);
        ALogger.LIZJ("LiveLiteContextImpl", StringBuilderCache.release(sb));
        return C280390As6.LIZ(j, null, bundle);
    }

    @Override // X.InterfaceC280600AsR
    public boolean startLiveByUri(Context context, long j, String uri, Bundle extraBundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        return this.depend.LJI(context, uri);
    }

    @Override // X.InterfaceC280600AsR
    public void startLive(Context context, long j, String originUri, Bundle extraBundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        try {
            Uri.Builder builderBuildUpon = Uri.parse(originUri).buildUpon();
            builderBuildUpon.appendQueryParameter("live.intent.check_live_lite_extra_bundle", ProfileManager.VERSION);
            InterfaceC280600AsR.LIZ.getClass();
            Long lValueOf = Long.valueOf(j);
            Map<Long, Bundle> map = C280610AsS.LIZIZ;
            map.put(lValueOf, extraBundle);
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            boolean zStartLiveByUri = startLiveByUri(context, j, string, extraBundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLive smooth by originUri: ");
            sb.append(zStartLiveByUri);
            ALogger.LIZJ("ILiveLiteContext", StringBuilderCache.release(sb));
            if (!zStartLiveByUri) {
                map.remove(Long.valueOf(j));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv12.ili3", "stliv", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.LIZIZ().e("ILiveLiteContext", "startLive no smooth error", th);
            startLiveByUri(context, j, originUri, new Bundle());
        }
    }
}
