package X;

import android.content.DialogInterface;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ADJUST_FULL_DISPLAY;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* renamed from: X.0nkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450660nkD implements Observer<KVData>, InterfaceC1450260njZ {
    public boolean a;
    public boolean b;
    public boolean c;
    public long d;
    public long e;
    public View f;
    public final InterfaceC304790BqM g;
    public final DataCenter h;
    public long i;
    public Room j;
    public View k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f3345m;
    public ViewGroup n;
    public C1450640nkB o;
    public Configuration p;
    public Disposable q;
    public boolean r;
    public final Queue<KVData> s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f3346t;
    public final C1450670nkE u;
    public final DialogInterfaceOnKeyListenerC1450210njU v;
    public final ViewOnTouchListenerC1450240njX w;
    public final CompositeDisposable x;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    @Override // androidx.lifecycle.Observer
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(com.bytedance.ies.sdk.widgets.KVData r16) {
        /*
            Method dump skipped, instructions count: 2246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450660nkD.onChanged(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    public final void LIZ() {
        if (LIVE_ENABLE_ADJUST_FULL_DISPLAY.INSTANCE.getValue().booleanValue()) {
            this.o.LIZ();
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f3345m.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.topMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f3345m, layoutParams);
        this.o.LJ();
    }

    public static void LIZJ(boolean z) {
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            InterfaceC912590ZkM featureManager = iFeatureService.getFeatureManager();
            Boolean boolValueOf = Boolean.valueOf(z);
            FeatureType featureType = FeatureType.DYNAMIC;
            featureManager.LJIILL("cmd_screenshot_live_room", boolValueOf, featureType);
            if (z) {
                iFeatureService.getFeatureManager().LJIILL("cmd_screenshot_live_room_time", Long.valueOf(System.currentTimeMillis()), featureType);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        Room room;
        InterfaceC1450700nkH interfaceC1450700nkH;
        HSImageView hSImageViewY0;
        int i;
        if (this.g != null && (room = this.j) != null && room.isLiveTypeAudio()) {
            C0QK2 c0qk2 = ((C1450070njG) this.g).k;
            if (c0qk2 != null && (hSImageViewY0 = c0qk2.y0()) != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 4;
                }
                hSImageViewY0.setVisibility(i);
            }
            InterfaceC1452270nmo interfaceC1452270nmo = ((C1450070njG) this.g).f3340O.LIZ;
            if (interfaceC1452270nmo != null && (interfaceC1450700nkH = (InterfaceC1450700nkH) interfaceC1452270nmo.LIZLLL(InterfaceC1450700nkH.class)) != null) {
                interfaceC1450700nkH.LIZ(z);
            }
        }
    }

    public void onEvent(C1450710nkI c1450710nkI) {
        Room room = this.j;
        if (room != null && !room.isLiveTypeAudio()) {
            long j = c1450710nkI.LIZ;
            Iterator<Gift> it = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getStickerGifts().iterator();
            while (it.hasNext()) {
                if (it.next().getPrimaryEffectId() == j) {
                    this.j.getId();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0nkE] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0njU] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0njX] */
    public C1450660nkD(InterfaceC304790BqM interfaceC304790BqM, DataCenter dataCenter, long j) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f3346t = compositeDisposable;
        this.u = new AbstractC1639400sed() { // from class: X.0nkE
            @Override // X.AbstractC1639400sed
            public final void LIZIZ(List<IGiftPage> list) {
                Room room = this.LIZ.j;
                if (room != null && !room.isLiveTypeAudio()) {
                    this.LIZ.j.getId();
                }
            }
        };
        this.v = new DialogInterface.OnKeyListener() { // from class: X.0njU
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return false;
            }
        };
        this.w = new View.OnTouchListener() { // from class: X.0njX
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return false;
            }
        };
        this.x = new CompositeDisposable();
        this.g = interfaceC304790BqM;
        this.h = dataCenter;
        this.a = false;
        this.b = false;
        this.c = false;
        this.i = j;
        compositeDisposable.clear();
        dataCenter.observeForever("cmd_pk_state_change", this);
        dataCenter.observeForever("cmd_screenshot_live_room", this);
        dataCenter.observeForever("cmd_equal_talkroom_state_change", this);
        dataCenter.observeForever("cmd_link_cross_room_before_start_pk", this);
        dataCenter.observeForever("cmd_link_cross_room_before_multi_link", this);
        dataCenter.observeForever("cmd_link_switch_video_resolution_for_short_video", this);
        dataCenter.observeForever("cmd_video_gift_start", this);
        dataCenter.observeForever("cmd_what_audience_join_self_link", this);
        dataCenter.observeForever("cmd_what_adjust_preview_4_random_rematch", this);
        dataCenter.observeForever("cmd_what_audience_join_guest_link", this);
        dataCenter.observeForever("cmd_video_talkroom_state_change", this);
        dataCenter.observeForever("cmd_multi_state_change", this);
        dataCenter.observeForever("cmd_pk_state_change_fold_screen", this);
        dataCenter.lambda$put$1("data_guess_game_show", Boolean.FALSE);
    }
}
