package X;

import Y.AObjectS746S0100000_28;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastUrlUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.projectscreen.TeenCastUrlFetcher;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0k9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312800k9r extends CastSourceUIDepend implements ICastSourceUIPlayerListener {
    public static final C1312800k9r a;
    public static WeakReference<Context> b;
    public static WeakReference<Fragment> c;
    public static WeakReference<InterfaceC1309030k3m> d;
    public static WeakReference<C1304650jwi> e;
    public static Aweme f;
    public static Video g;
    public static String h;
    public static MobParams i;
    public static String j;
    public static boolean k;
    public static final List<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public static final C788290UpM f3156m;
    public static final C1312800k9r n;
    public static boolean o;

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean canGetSSID() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        return 2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getSceneId() {
        return 103;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onLoading() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPaused() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlay() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayCommandSuccess() {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayError(int i2, int i3, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPlayerDeviceChanged(ICastSourceUIDevice changedDevice) {
        Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onResolutionChanged(ResolutionInfo resolutionInfo) {
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onStopPlay() {
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean searchNeedStartControl() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportChangeResolution() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAlbumId() {
        TeenAlbumInfo teenAlbumInfo;
        Aweme aweme = f;
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null) {
            return teenAlbumInfo.getAlbumId();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getVideoId() {
        String strLIZIZ = C1311660k81.LIZIZ(f);
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    static {
        C1312800k9r c1312800k9r = new C1312800k9r();
        a = c1312800k9r;
        l = new ArrayList();
        f3156m = C788290UpM.a;
        n = c1312800k9r;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(100000, Boolean.TRUE));
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onExitCasting() {
        C1304650jwi c1304650jwi;
        MutableLiveData<Boolean> mutableLiveData;
        super.onExitCasting();
        WeakReference<C1304650jwi> weakReference = e;
        if (weakReference != null && (c1304650jwi = weakReference.get()) != null && (mutableLiveData = c1304650jwi.q) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        LIZ();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.e = false;
        c1311970k8W.LIZIZ();
        c1311970k8W.LJIIIIZZ();
    }

    public static void LIZ() {
        Fragment fragment;
        WeakReference<C1304650jwi> weakReference;
        C1304650jwi c1304650jwi;
        MutableLiveData<List<Aweme>> mutableLiveData;
        try {
            WeakReference<Fragment> weakReference2 = c;
            if (weakReference2 != null && (fragment = weakReference2.get()) != null && fragment.getViewLifecycleOwner() != null && (weakReference = e) != null && (c1304650jwi = weakReference.get()) != null && (mutableLiveData = c1304650jwi.a) != null) {
                mutableLiveData.removeObserver(f3156m);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.com12.pro49.tee18", "cledepd", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        ((ArrayList) l).clear();
        b = null;
        c = null;
        f = null;
        g = null;
        h = null;
        i = null;
        d = null;
        e = null;
        j = null;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onComplete() {
        Integer numLIZIZ;
        C1304650jwi c1304650jwi;
        Context context;
        Fragment fragment;
        InterfaceC1309030k3m interfaceC1309030k3m;
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        if (castSourceUIManager.getCurrentCastingSceneId() == 103 && (numLIZIZ = LIZIZ(f)) != null) {
            int iIntValue = numLIZIZ.intValue();
            WeakReference<C1304650jwi> weakReference = e;
            C1304650jwi c1304650jwi2 = null;
            if (weakReference != null) {
                c1304650jwi = weakReference.get();
            } else {
                c1304650jwi = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayComplete：position=");
            sb.append(iIntValue);
            sb.append("，by cache");
            StringBuilderCache.release(sb);
            WeakReference<Context> weakReference2 = b;
            if (weakReference2 != null) {
                context = weakReference2.get();
            } else {
                context = null;
            }
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(l, iIntValue);
            WeakReference<Fragment> weakReference3 = c;
            if (weakReference3 != null) {
                fragment = weakReference3.get();
            } else {
                fragment = null;
            }
            String str = h;
            MobParams mobParams = i;
            WeakReference<InterfaceC1309030k3m> weakReference4 = d;
            if (weakReference4 != null) {
                interfaceC1309030k3m = weakReference4.get();
            } else {
                interfaceC1309030k3m = null;
            }
            WeakReference<C1304650jwi> weakReference5 = e;
            if (weakReference5 != null) {
                c1304650jwi2 = weakReference5.get();
            }
            LIZJ(context, aweme, fragment, str, mobParams, interfaceC1309030k3m, c1304650jwi2);
            if (c1304650jwi != null) {
                MutableLiveData<Integer> mutableLiveData = c1304650jwi.f3141m;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(Integer.valueOf(iIntValue));
                }
                MutableLiveData<Boolean> mutableLiveData2 = c1304650jwi.q;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
            }
            a.getClass();
            castSourceUIManager.forceReplay(n);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onDeviceParamsUpdate(String str) {
        ICastSourceUIPlayerListener.DefaultImpls.onDeviceParamsUpdate(this, str);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onReceiveMediaInfoChanged(PlayMediaInfo playMediaInfo) {
        ICastSourceUIPlayerListener.DefaultImpls.onReceiveMediaInfoChanged(this, playMediaInfo);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onSwitchDecodeTypeResult(int i2) {
        ICastSourceUIPlayerListener.DefaultImpls.onSwitchDecodeTypeResult(this, i2);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onCastPlayResult(OnCastPlayResultInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ICastSourceUIPlayerListener.DefaultImpls.onCastPlayResult(this, info);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void getPlayInfo(IGetPlayInfoCallback callback) {
        String requestId;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = TeenCastUrlFetcher.LIZ;
        Video video = g;
        Aweme aweme = f;
        AObjectS746S0100000_28 aObjectS746S0100000_28 = new AObjectS746S0100000_28(callback, 3);
        AObjectS746S0100000_28 aObjectS746S0100000_282 = new AObjectS746S0100000_28(callback, 4);
        if (video == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchUrl：code=-300006,msg=");
            sb.append("视频为空");
            StringBuilderCache.release(sb);
            aObjectS746S0100000_282.invoke(-300006, "视频为空");
            return;
        }
        CastUrlUtils castUrlUtils = CastUrlUtils.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        castUrlUtils.fetchCastUrlFromLocal(103, video, requestId, new ALambdaS331S0300000_11((Function2) aObjectS746S0100000_28, (Function2<? super String, ? super Integer, Unit>) video, (Video) aObjectS746S0100000_282, (Function2<? super Integer, ? super String, Unit>) 154));
    }

    public static Integer LIZIZ(Aweme aweme) {
        Integer currentEpisode;
        TeenAlbumStatus status;
        TeenAlbumInfo teenAlbumInfo;
        TeenAlbumStatus status2;
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null && (status2 = teenAlbumInfo.getStatus()) != null) {
            currentEpisode = status2.getCurrentEpisode();
        } else {
            currentEpisode = null;
        }
        if (currentEpisode == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNextAweme：aweme=");
            sb.append(aweme);
            sb.append(",curEpisode=null");
            StringBuilderCache.release(sb);
            return null;
        }
        Iterator it = ((ArrayList) l).iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                TeenAlbumInfo teenAlbumInfo2 = ((Aweme) it.next()).teenAlbumInfo;
                if (teenAlbumInfo2 != null && (status = teenAlbumInfo2.getStatus()) != null) {
                    Integer currentEpisode2 = status.getCurrentEpisode();
                    int iIntValue = currentEpisode.intValue() + 1;
                    if (currentEpisode2 != null && currentEpisode2.intValue() == iIntValue) {
                        break;
                    }
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(l, i2);
        if (aweme2 != null) {
            if (!C1311660k81.LIZ(aweme2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getNextAweme from cache：disallow awemeId=");
                sb2.append(aweme2.getAid());
                StringBuilderCache.release(sb2);
                return LIZIZ(aweme2);
            }
            Video video = aweme2.getVideo();
            if (video != null && video.getHeight() > video.getWidth()) {
                return null;
            }
            return Integer.valueOf(i2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getNextAweme：aweme=");
        sb3.append(aweme);
        sb3.append(",nextPosition=");
        sb3.append(i2);
        StringBuilderCache.release(sb3);
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void appendLogExtra(JSONObject params) throws JSONException {
        String requestId;
        Object albumId;
        Object uid;
        Object objValueOf;
        Object objValueOf2;
        Integer numValueOf;
        Object fromUserId;
        Video video;
        Video video2;
        Video video3;
        Video video4;
        HashMap<String, String> extraMob;
        User author;
        TeenAlbumInfo teenAlbumInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = f;
        Integer numValueOf2 = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        params.put("impr_id", requestId);
        params.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        params.put("aweme_enter_from", h);
        params.put("group_id", C1311660k81.LIZIZ(f));
        Aweme aweme2 = f;
        if (aweme2 != null && (teenAlbumInfo = aweme2.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        params.put("album_id", albumId);
        Aweme aweme3 = f;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        params.put("author_id", uid);
        params.put("is_screen_cast", CastSourceUIManager.INSTANCE.isCasting() ? 1 : 0);
        params.put("scene_id", 103);
        MobParams mobParams = i;
        if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
            for (Map.Entry<String, String> entry : extraMob.entrySet()) {
                params.put(entry.getKey(), entry.getValue());
            }
        }
        Aweme aweme4 = f;
        if (aweme4 != null && (video4 = aweme4.getVideo()) != null) {
            objValueOf = Integer.valueOf(video4.getHeight());
        } else {
            objValueOf = null;
        }
        params.put("item_height", objValueOf);
        Aweme aweme5 = f;
        if (aweme5 != null && (video3 = aweme5.getVideo()) != null) {
            objValueOf2 = Integer.valueOf(video3.getWidth());
        } else {
            objValueOf2 = null;
        }
        params.put("item_width", objValueOf2);
        Aweme aweme6 = f;
        if (aweme6 != null && (video2 = aweme6.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf = null;
        }
        Aweme aweme7 = f;
        if (aweme7 != null && (video = aweme7.getVideo()) != null) {
            numValueOf2 = Integer.valueOf(video.getWidth());
        }
        if (numValueOf != null && numValueOf2 != null && numValueOf2.intValue() > 0) {
            if (numValueOf.intValue() / numValueOf2.intValue() < 1) {
                params.put("group_type", "landscape");
            } else {
                params.put("group_type", "no_landscape");
            }
        }
        Aweme aweme8 = f;
        if (aweme8 == null || (fromUserId = aweme8.getFromUserId()) == null) {
            fromUserId = "";
        }
        params.put("cast_user_id", fromUserId);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent("16451842", intent);
        HashMap map = new HashMap();
        map.put("scene_id", "103");
        String str = h;
        if (str == null) {
            str = "Teen";
        }
        map.put("enter_from", str);
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, map);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onPositionUpdate(long j2, long j3) throws Resources.NotFoundException {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPositionUpdate, duration=");
        sb.append(j2);
        sb.append(", position=");
        sb.append(j3);
        StringBuilderCache.release(sb);
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        if (castSourceUIManager.getCurrentCastingSceneId() == 103 && !k && j2 > ImSdkSlowDbOpCostLimitSettings.DEFAULT && 6000 + j3 > j2 && LIZIZ(f) != null) {
            k = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPositionUpdate,sendToast duration=");
            sb2.append(j2);
            sb2.append(", position=");
            sb2.append(j3);
            StringBuilderCache.release(sb2);
            ICastSourceUIDevice castingDevice = castSourceUIManager.getCastingDevice();
            Resources resources = ApplicationHolder.getResources();
            if (resources != null) {
                string = resources.getString(R.string.__res_0x7f1188a7);
            } else {
                string = null;
            }
            castSourceUIManager.sendToast(castingDevice, string);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onSearchPageClose(Context context, boolean z, int i2) {
        super.onSearchPageClose(context, z, i2);
        if (i2 == 1) {
            LIZ();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onControlPageClose(Context context, boolean z, int i2) {
        WeakReference<C1304650jwi> weakReference;
        C1304650jwi c1304650jwi;
        MutableLiveData<Boolean> mutableLiveData;
        Fragment fragment;
        FragmentActivity activity;
        if (z) {
            if (i2 == 1) {
                WeakReference<Fragment> weakReference2 = c;
                if (weakReference2 != null && (fragment = weakReference2.get()) != null && (activity = fragment.getActivity()) != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            }
            if (i2 != 2 || (weakReference = e) == null || (c1304650jwi = weakReference.get()) == null || (mutableLiveData = c1304650jwi.q) == null) {
                return;
            }
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onDeviceSelected(boolean z, ICastSourceUIDevice iCastSourceUIDevice, ICastSourceUIDevice newDevice) {
        C1304650jwi c1304650jwi;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        super.onDeviceSelected(z, iCastSourceUIDevice, newDevice);
        WeakReference<C1304650jwi> weakReference = e;
        if (weakReference != null && (c1304650jwi = weakReference.get()) != null && (mutableLiveData = c1304650jwi.q) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        a.getClass();
        castSourceUIManager.forceReplay(n);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
    public final void onVideoSwitched(String str, String str2, boolean z, int i2) {
        ICastSourceUIPlayerListener.DefaultImpls.onVideoSwitched(this, str, str2, z, i2);
    }

    public static void LIZJ(Context context, Aweme aweme, Fragment fragment, String str, MobParams mobParams, InterfaceC1309030k3m interfaceC1309030k3m, C1304650jwi c1304650jwi) {
        Context context2;
        String aid;
        MutableLiveData<List<Aweme>> mutableLiveData;
        MutableLiveData<List<Aweme>> mutableLiveData2;
        List<Aweme> value;
        Fragment fragment2;
        InterfaceC1309030k3m interfaceC1309030k3m2;
        C1304650jwi c1304650jwi2;
        WeakReference<Context> weakReference = b;
        Video video = null;
        if (weakReference != null) {
            context2 = weakReference.get();
        } else {
            context2 = null;
        }
        if (Intrinsics.areEqual(context2, context)) {
            WeakReference<Fragment> weakReference2 = c;
            if (weakReference2 != null) {
                fragment2 = weakReference2.get();
            } else {
                fragment2 = null;
            }
            if (Intrinsics.areEqual(fragment2, fragment) && Intrinsics.areEqual(f, aweme)) {
                Video video2 = g;
                if (Intrinsics.areEqual(video2, video2) && Intrinsics.areEqual(h, str) && Intrinsics.areEqual(i, mobParams)) {
                    WeakReference<InterfaceC1309030k3m> weakReference3 = d;
                    if (weakReference3 != null) {
                        interfaceC1309030k3m2 = weakReference3.get();
                    } else {
                        interfaceC1309030k3m2 = null;
                    }
                    if (Intrinsics.areEqual(interfaceC1309030k3m2, interfaceC1309030k3m)) {
                        WeakReference<C1304650jwi> weakReference4 = e;
                        if (weakReference4 != null) {
                            c1304650jwi2 = weakReference4.get();
                        } else {
                            c1304650jwi2 = null;
                        }
                        if (Intrinsics.areEqual(c1304650jwi2, c1304650jwi)) {
                            String str2 = j;
                            if (Intrinsics.areEqual(str2, str2)) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDependData id=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        b = new WeakReference<>(context);
        c = new WeakReference<>(fragment);
        f = aweme;
        if (aweme != null) {
            video = aweme.getVideo();
        }
        g = video;
        h = str;
        i = mobParams;
        d = new WeakReference<>(interfaceC1309030k3m);
        e = new WeakReference<>(c1304650jwi);
        j = C1311660k81.LIZIZ(aweme);
        k = false;
        ArrayList arrayList = (ArrayList) l;
        arrayList.clear();
        if (c1304650jwi != null && (mutableLiveData2 = c1304650jwi.a) != null && (value = mutableLiveData2.getValue()) != null) {
            arrayList.addAll(value);
        }
        if (fragment != null) {
            try {
                LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
                if (viewLifecycleOwner != null && c1304650jwi != null && (mutableLiveData = c1304650jwi.a) != null) {
                    mutableLiveData.observe(viewLifecycleOwner, f3156m);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.com12.pro49.tee18", "udepd", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateDependData observe error：");
                sb2.append(th.getMessage());
                StringBuilderCache.release(sb2);
            }
        }
    }
}
