package com.bytedance.android.livesdk.chatroom.ui;

import X.AnonymousClass0701;
import X.C0WW3;
import X.C1637570sbg;
import X.C197309121o;
import X.C21244117y8;
import X.C274780Aj3;
import X.C945080aal;
import X.InterfaceC1767806pN;
import X.InterfaceC1774330wAG;
import X.InterfaceC18484075r;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.ui.QuickShotPresenter;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class QuickShotPresenter {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final IRoom LIZJ;
    public final InterfaceC1767806pN LIZLLL;
    public VideoViewParams LJ;

    public final void LIZIZ(final long j) {
        final Activity activity;
        Context context = this.LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ILivePlayerClient iLivePlayerClientCurrentClient = AnonymousClass0701.LJIILL().currentClient();
            if (iLivePlayerClientCurrentClient != null) {
                iLivePlayerClientCurrentClient.saveFrame(new Function1<Bitmap, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.ui.QuickShotPresenter$onClickQuickShotBtn$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null) {
                            this.this$0.LIZ(activity, bitmap2, j, jCurrentTimeMillis);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void LIZJ(final long j, final Bitmap bitmap) {
        VideoViewParams videoViewParams;
        if (bitmap != null) {
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) == null) {
                videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
            }
            this.LJ = videoViewParams;
            Observable observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.06zv
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String nickName;
                    float f;
                    Room roomLJIJI;
                    VSRoom vSRoom;
                    EpisodeExtraInfo episodeExtra;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Bitmap bitmap2 = bitmap;
                    C070E c070eLJIL = AnonymousClass0701.LJIL();
                    QuickShotPresenter quickShotPresenter = this;
                    Context context = quickShotPresenter.LIZ;
                    IBaseUser owner = quickShotPresenter.LIZJ.getOwner();
                    if (owner == null || (nickName = owner.getNickName()) == null) {
                        nickName = "";
                    }
                    View quickShotWatermark = c070eLJIL.getQuickShotWatermark(context, nickName);
                    C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
                    if (c07jvLJIJI != null && (roomLJIJI = c07jvLJIJI.LJIJI()) != null && (vSRoom = (VSRoom) roomLJIJI.castToOrNull(VSRoom.class)) != null && (episodeExtra = vSRoom.getEpisodeExtra()) != null && episodeExtra.style == 2) {
                        f = 0.03f;
                    } else {
                        f = 0.07f;
                    }
                    Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                    if (quickShotWatermark != null) {
                        quickShotWatermark.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(quickShotWatermark.getMeasuredWidth(), quickShotWatermark.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        quickShotWatermark.layout(0, 0, quickShotWatermark.getMeasuredWidth(), quickShotWatermark.getMeasuredHeight());
                        quickShotWatermark.draw(canvas);
                        int height = (int) (bitmap2.getHeight() * f);
                        float f2 = height;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (int) ((quickShotWatermark.getMeasuredWidth() / quickShotWatermark.getMeasuredHeight()) * f2), height, false);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2.getWidth(), bitmap2.getHeight(), bitmap2.getConfig());
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                        Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                        canvas2.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                        canvas2.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0.0f, bitmap2.getHeight() - f2, (Paint) null);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        bitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j2 = j;
                    InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("status", ProfileManager.VERSION), TuplesKt.to("sessionId", String.valueOf(j2)), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZ = "live";
                    c274780Aj3.LJFF = "other";
                    c274780Aj3.LIZIZ = "live_detail";
                    interfaceC18484075rLJIIJJI.sendLog("livesdk_quick_shot_generate_frame", mapMapOf, c274780Aj3, IRoom.class);
                    return bitmap2;
                }
            });
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableFromCallable.compose(new C945080aal()).subscribeOn(AndroidSchedulers.mainThread()).map(new AFunctionS439S0100000_3((Function1) new ALambdaS32S0100100_3(this, j, 8), 18)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(this, j, 9), 245), new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(this, j, 10), 245));
        }
    }

    public QuickShotPresenter(Context currentContext, DataCenter currentDataCenter, IRoom mRoom, InterfaceC1767806pN callback) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentDataCenter, "currentDataCenter");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = currentContext;
        this.LIZIZ = currentDataCenter;
        this.LIZJ = mRoom;
        this.LIZLLL = callback;
        this.LJ = new VideoViewParams(0, 0, 0, 0.0f);
    }

    public final void LIZ(Activity activity, final Bitmap it, final long j, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("status", ProfileManager.VERSION), TuplesKt.to("sessionId", String.valueOf(j)), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis)));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        interfaceC18484075rLJIIJJI.sendLog("livesdk_quick_shot_catch_frame", mapMapOf, c274780Aj3, IRoom.class);
        if ((Build.VERSION.SDK_INT >= 30 && activity.getApplicationInfo().targetSdkVersion >= 30) || C197309121o.LJ(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            LIZJ(j, it);
        } else {
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.06zt
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    this.LIZJ(j, it);
                }
            }, null, TokenCert.Companion.with("bpea-live_quick_shot_request_permission"), "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }
}
