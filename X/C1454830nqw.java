package X;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.broadcast.BroadcastCommonService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454830nqw implements C07VH, InterfaceC1447900nfl {
    public final /* synthetic */ BroadcastCommonService a = new BroadcastCommonService();

    @Override // X.InterfaceC1447900nfl
    public final void LIZIZ(boolean z) {
        this.a.LIZIZ(z);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC659480Pn5 LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC1447900nfl
    public final boolean LIZLLL(int i) {
        return this.a.LIZLLL(i);
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJFF(Context context, boolean z) {
        this.a.LJFF(context, z);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC1433380nIL LJII() {
        return this.a.LJII();
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJIIJJI(Context context, String str, Error error) {
        this.a.LJIIJJI(context, str, error);
    }

    @Override // X.InterfaceC1447900nfl
    public final Observable<Integer> LJIILIIL() {
        return this.a.LJIILIIL();
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJIILL(Context context, InterfaceC639450Ovs liveStream, boolean z, Function0<Unit> successCallback, Function0<Unit> failedCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failedCallBack, "failedCallBack");
        this.a.LJIILL(context, liveStream, z, successCallback, failedCallBack);
    }

    @Override // X.InterfaceC1447900nfl
    public final int LJIILLIIL(InterfaceC639450Ovs interfaceC639450Ovs) {
        return this.a.LJIILLIIL(interfaceC639450Ovs);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC314930CGa createDigitAvatarPreView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.createDigitAvatarPreView(context);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC314190CDe createLinkInRoomView(InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i) {
        return this.a.createLinkInRoomView(interfaceC639450Ovs, context, i);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2) {
        return this.a.createVideoTalkView(context, str, z, z2, z3, c0pl2);
    }

    @Override // X.InterfaceC1447900nfl
    public final String getLiveCoreVersion() {
        return this.a.getLiveCoreVersion();
    }

    @Override // X.InterfaceC1447900nfl
    public final <T> Class<T> getWidgetClass(int i) {
        return this.a.getWidgetClass(i);
    }

    @Override // X.InterfaceC1447900nfl
    public final void init() {
        this.a.init();
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC670560QBv linkEffectHelper() {
        return this.a.linkEffectHelper();
    }

    @Override // X.InterfaceC1447900nfl
    public final AnnieXWebKit loadAnnieXWebKit(Context context, Uri uri, String str, MethodFinder methodFinder, Map<String, ? extends Object> map, Function2<? super String, ? super WebView, Void> function2, Function2<? super String, ? super Throwable, Void> function22) {
        return this.a.loadAnnieXWebKit(context, uri, str, methodFinder, map, function2, function22);
    }

    @Override // X.InterfaceC1447900nfl
    public final void markEnterSceneFromJsb(int i) {
        this.a.markEnterSceneFromJsb(i);
    }

    @Override // X.InterfaceC1447900nfl
    public final void markPopupShown(int i) {
        this.a.markPopupShown(i);
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1447900nfl
    public final void openPosterGenerateDialog(Context context, C1410530mhU posterInfo) {
        Intrinsics.checkNotNullParameter(posterInfo, "posterInfo");
        this.a.openPosterGenerateDialog(context, posterInfo);
    }

    @Override // X.InterfaceC1447900nfl
    public final void openRoomChoosePVCountDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
        this.a.openRoomChoosePVCountDialog(fragmentActivity, room, liveMode);
    }

    @Override // X.InterfaceC1447900nfl
    public final void openRoomIntroDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.a.openRoomIntroDialog(fragmentActivity, room, liveMode, l, c1442240nWd, function1, function12);
    }

    @Override // X.InterfaceC1447900nfl
    public final void openRoomIntroMediaDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
        this.a.openRoomIntroMediaDialog(fragmentActivity, room, liveMode);
    }

    @Override // X.InterfaceC1447900nfl
    public final Object provideToolbarBehavior(int i, List<? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.a.provideToolbarBehavior(i, args);
    }

    @Override // X.InterfaceC1447900nfl
    public final void showAddAnchorShowDialog(Context context, int i, int i2, InterfaceC1369305Hk interfaceC1369305Hk) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.showAddAnchorShowDialog(context, i, i2, interfaceC1369305Hk);
    }

    @Override // X.InterfaceC1447900nfl
    public final InterfaceC1438010nPo LJIILJJIL() {
        return this.a.b;
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastGlobalOnlyScope", "GlobalBroadcastCommonService onStart");
    }

    @Override // X.InterfaceC1447900nfl
    public final C657570Pk0 LIZ() {
        this.a.getClass();
        return new C657570Pk0();
    }

    @Override // X.InterfaceC1447900nfl
    public final C1449060nhd LJIIIIZZ() {
        this.a.getClass();
        return new C1449060nhd();
    }

    @Override // X.InterfaceC1447900nfl
    public final C657550Pjy LJIIJ() {
        this.a.getClass();
        return new C657550Pjy();
    }

    @Override // X.InterfaceC1447900nfl
    public final void LJIIIZ(C1445180nbN c1445180nbN) {
        this.a.b = c1445180nbN;
    }

    @Override // X.InterfaceC1447900nfl
    public final C0CDJ createVoiceRoomVideoView(Context context, String str) {
        this.a.getClass();
        return new C659490Pn6(context, str);
    }

    @Override // X.InterfaceC1447900nfl
    public final C0C78 createLinkVideoView(Context context, C312720C7n c312720C7n, String str, boolean z) {
        this.a.getClass();
        return new C670490QBo(context, c312720C7n, str, z);
    }
}
