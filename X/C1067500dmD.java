package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelCombineViewModel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067500dmD extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final LifecycleOwner a;
    public final C117Y b;
    public SmartAvatarImageView c;
    public DuxTextView d;
    public DuxCheckBox e;
    public InterfaceC1082820eAv f;
    public RelationUserNameBlock g;
    public C1033440ctH h;
    public CFSelectPanelCombineViewModel i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067500dmD(LifecycleOwner lifecycleOwner, C117Y c117y, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = lifecycleOwner;
        this.b = c117y;
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0dmI
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                RelationUserNameBlock relationUserNameBlock;
                IImUserActiveService userActiveStatusService;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.getClass();
                }
                if (event == Lifecycle.Event.ON_CREATE) {
                    C1067500dmD c1067500dmD = this.a;
                    c1067500dmD.c = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1067500dmD.itemView, R.id.c_h_res_0x7f0a199b);
                    c1067500dmD.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1067500dmD.itemView, R.id.c_i_res_0x7f0a199c);
                    DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1067500dmD.itemView, R.id.c_5);
                    c1067500dmD.e = duxCheckBox;
                    if (duxCheckBox != null) {
                        duxCheckBox.setEnabled(true);
                    }
                    DuxCheckBox duxCheckBox2 = c1067500dmD.e;
                    if (duxCheckBox2 != null) {
                        duxCheckBox2.setClickable(false);
                    }
                    DuxTextView duxTextView = c1067500dmD.d;
                    ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ = null;
                    if (duxTextView != null) {
                        C19439810un c19439810un = new C19439810un();
                        c19439810un.LJ = c1067500dmD.a;
                        c19439810un.LIZ = false;
                        relationUserNameBlock = new RelationUserNameBlock(duxTextView, null, new C19439710um(c19439810un));
                    } else {
                        relationUserNameBlock = null;
                    }
                    c1067500dmD.g = relationUserNameBlock;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                        activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1067500dmD.itemView, R.id.ntz), UserActiveFetchScene.FRIEND_LIST, c1067500dmD.itemView.getContext());
                    }
                    c1067500dmD.f = activeStatusViewHolderHolderLJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1067500dmD.itemView, new ACListenerS61S0100000_24(c1067500dmD, 146));
                    LifecycleOwner lifecycleOwner2 = c1067500dmD.a;
                    Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    c1067500dmD.i = C1069780dpt.LIZ((Fragment) lifecycleOwner2);
                }
            }
        });
    }
}
