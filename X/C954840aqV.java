package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.profile.event.EventHub;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954840aqV implements InterfaceC954850aqW, InterfaceC954870aqY {
    public final InterfaceC954850aqW a;
    public final InterfaceC954870aqY b;

    @Override // X.InterfaceC954850aqW
    public final DataCenter Bc() {
        return this.a.Bc();
    }

    @Override // X.InterfaceC954850aqW
    public final Property<AbstractC1443570nYm<NewProfileUser>> Em() {
        return this.a.Em();
    }

    @Override // X.InterfaceC954850aqW
    public final int En(Boolean bool) {
        return this.a.En(bool);
    }

    @Override // X.InterfaceC954850aqW
    public final void Eu0(Observable<Object> wait) {
        Intrinsics.checkNotNullParameter(wait, "wait");
        this.a.Eu0(wait);
    }

    @Override // X.InterfaceC954850aqW
    public final ProfileMonitor Fe() {
        return this.a.Fe();
    }

    @Override // X.InterfaceC954850aqW
    public final NewProfileUser I() {
        return this.a.I();
    }

    @Override // X.InterfaceC954850aqW
    public final IBaseUser L5() {
        return this.a.L5();
    }

    @Override // X.InterfaceC954870aqY
    public final InterfaceC954480apv LIZIZ(int i) {
        return this.b.LIZIZ(i);
    }

    @Override // X.InterfaceC954870aqY
    public final Integer LIZJ() {
        return this.b.LIZJ();
    }

    @Override // X.InterfaceC954870aqY
    public final void LIZLLL(C0WSB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.LIZLLL(listener);
    }

    @Override // X.InterfaceC954870aqY
    public final Integer LJ() {
        return this.b.LJ();
    }

    @Override // X.InterfaceC954870aqY
    public final void LJFF(C0WSB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.LJFF(listener);
    }

    @Override // X.InterfaceC954870aqY
    public final int LJI() {
        return this.b.LJI();
    }

    @Override // X.InterfaceC954850aqW
    public final boolean LLIIIL() {
        return this.a.LLIIIL();
    }

    @Override // X.InterfaceC954850aqW
    public final void Le(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.Le(activity, z);
    }

    @Override // X.InterfaceC954850aqW
    public final C955830as6 Qi() {
        return this.a.Qi();
    }

    @Override // X.InterfaceC954850aqW
    public final void R31() {
        this.a.R31();
    }

    @Override // X.InterfaceC954850aqW
    public final void Xa(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.Xa(activity, false);
    }

    @Override // X.InterfaceC954850aqW
    public final boolean aa0() {
        return this.a.aa0();
    }

    @Override // X.InterfaceC954850aqW
    public final void ai(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.ai(activity);
    }

    @Override // X.InterfaceC954850aqW
    public final Property<C955810as4> ao0() {
        return this.a.ao0();
    }

    @Override // X.InterfaceC954850aqW
    public final void bi(TrackArea area, String name) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(name, "name");
        this.a.bi(area, name);
    }

    @Override // X.InterfaceC954850aqW
    public final void dismiss() {
        this.a.dismiss();
    }

    @Override // X.InterfaceC954850aqW
    public final EventHub getEventHub() {
        return this.a.getEventHub();
    }

    @Override // X.InterfaceC954850aqW
    public final InterfaceC955840as7 getRoom() {
        return this.a.getRoom();
    }

    @Override // X.InterfaceC954850aqW
    public final UserProfileEvent ic() {
        return this.a.ic();
    }

    @Override // X.InterfaceC954850aqW
    public final boolean isPad() {
        return this.a.isPad();
    }

    @Override // X.InterfaceC954850aqW
    public final void jb1(String name, Map<? extends String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a.jb1(name, map);
    }

    @Override // X.InterfaceC954850aqW
    public final ProfileMode lb() {
        return this.a.lb();
    }

    @Override // X.InterfaceC954850aqW
    public final IImageModel nl(DressType dressType) {
        Intrinsics.checkNotNullParameter(dressType, "dressType");
        return this.a.nl(dressType);
    }

    @Override // X.InterfaceC954850aqW
    public final NewProfileTrackUseCase ph() {
        return this.a.ph();
    }

    @Override // X.InterfaceC954850aqW
    public final void sendLog(String eventName, Map<String, String> logMap, Object... args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(args, "args");
        this.a.sendLog(eventName, logMap, args);
    }

    @Override // X.InterfaceC954850aqW
    public final NewProfileUser tn() {
        return this.a.tn();
    }

    @Override // X.InterfaceC954850aqW
    public final String ug0() {
        return this.a.ug0();
    }

    @Override // X.InterfaceC954850aqW
    public final void wt(Context context, WhiteCategoryCert.SubCertInfo subCertInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.wt(context, subCertInfo);
    }

    @Override // X.InterfaceC954850aqW
    public final void z10(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.a.z10(map);
    }

    public C954840aqV(NewProfileInfoViewModel profileContext, C0WSD viewProfileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(viewProfileContext, "viewProfileContext");
        this.a = profileContext;
        this.b = viewProfileContext;
    }
}
