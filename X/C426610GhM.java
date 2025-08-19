package X;

import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.DraftItemView;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.mention.ExpandableMentionTextView;
import java.util.Map;

/* renamed from: X.0GhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426610GhM extends AbstractC425780Gg1<AwemeDraft> implements WeakHandler.IHandler, ByteXGenericLifecycleObserver {
    public ExpandableMentionTextView b;
    public ViewGroup c;
    public TextView d;
    public TextView e;
    public ImageView f;
    public SimpleDraweeView g;
    public int h;
    public ImageView i;
    public AppCompatCheckBox j;
    public DraftItemView k;
    public Space l;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f1576m;
    public boolean n;
    public boolean o;
    public final InterfaceC415940GCn<AwemeDraft> p;
    public final Context q;
    public long r;
    public final Map<ImageView, CloseableReference<CloseableImage>> s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f1577t;
    public View u;
    public ImageView v;
    public TextView w;
    public TextView x;
    public DmtTextView y;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.q, (Intent) message.obj);
    }

    public C426610GhM(View view, InterfaceC415940GCn interfaceC415940GCn) {
        super(view);
        this.b = (ExpandableMentionTextView) ViewCompat.requireViewById(view, R.id.bib);
        this.c = (ViewGroup) ViewCompat.requireViewById(view, R.id.pt6);
        this.y = (DmtTextView) ViewCompat.requireViewById(view, R.id.a13);
        this.d = (TextView) ViewCompat.requireViewById(view, R.id._17b_res_0x7f0ab6fe);
        this.e = (TextView) ViewCompat.requireViewById(view, R.id.bhc);
        this.f = (ImageView) ViewCompat.requireViewById(view, R.id.c_u_res_0x7f0a19d0);
        this.g = (SimpleDraweeView) ViewCompat.requireViewById(view, R.id.cover);
        this.h = (int) UIUtils.dip2Px(view.getContext(), 64.0f);
        this.f1577t = (TextView) ViewCompat.requireViewById(view, R.id.gib);
        this.i = (ImageView) ViewCompat.requireViewById(view, R.id.gh8);
        this.j = (AppCompatCheckBox) ViewCompat.requireViewById(view, R.id.checkbox);
        DraftItemView draftItemView = (DraftItemView) ViewCompat.requireViewById(view, R.id.lpe);
        this.k = draftItemView;
        draftItemView.setOnScrollListener(new C426620GhN(this));
        ViewCompat.requireViewById(view, R.id.gh3);
        this.l = (Space) ViewCompat.requireViewById(view, R.id.gh2);
        RelativeLayout relativeLayout = (RelativeLayout) ViewCompat.requireViewById(view, R.id.ghr);
        this.f1576m = relativeLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS46S0100000_9(this, 45));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.f1576m, new View.OnLongClickListener() { // from class: X.0GgK
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                C426610GhM c426610GhM = this.a;
                c426610GhM.p.Y2(c426610GhM.getAdapterPosition());
                return true;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.f1576m, new View.OnLongClickListener() { // from class: X.0GgF
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                C426610GhM c426610GhM = this.a;
                c426610GhM.getClass();
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && orNull.publishService().checkIsAlreadyPublished(view2.getContext())) {
                    c426610GhM.p.aQ(view2, (AwemeDraft) c426610GhM.a);
                    return true;
                }
                return true;
            }
        });
        this.u = ViewCompat.requireViewById(view, R.id._36__res_0x7f0ac399);
        this.v = (ImageView) ViewCompat.requireViewById(view, R.id.mwd);
        this.w = (TextView) ViewCompat.requireViewById(view, R.id._16__res_0x7f0ab6f9);
        this.x = (TextView) ViewCompat.requireViewById(view, R.id._2gm_res_0x7f0ab913);
        this.p = interfaceC415940GCn;
        Context context = view.getContext();
        this.q = context;
        Activity activityLIZ = C421590GYg.LIZ(context);
        if (activityLIZ instanceof FragmentActivity) {
            ((ComponentActivity) activityLIZ).getLifecycle().addObserver(this);
        }
        this.s = null;
    }
}
