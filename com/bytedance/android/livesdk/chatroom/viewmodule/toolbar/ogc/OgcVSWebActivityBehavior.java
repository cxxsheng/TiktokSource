package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ogc;

import X.AbstractC1128204Mr;
import X.AnonymousClass0701;
import X.C07JV;
import X.C1673506aA;
import X.C1724606iP;
import X.C1815506x4;
import X.C18479075m;
import X.C1888507Lc;
import X.C274780Aj3;
import X.InterfaceC1473450oKy;
import X.InterfaceC1702206en;
import X.InterfaceC1702406ep;
import X.InterfaceC1712106gO;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.uicomponent.DebouncingOnClickListener;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OgcVSWebActivityBehavior extends DebouncingOnClickListener implements InterfaceC1702206en {
    public final String d;
    public final IImageModel e;
    public final Integer f;
    public final IImageModel g;
    public final boolean h;
    public final List<Disposable> i;
    public DataCenter j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f6386m;
    public final Lazy n;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.InterfaceC1702206en
    public final Maybe<Drawable> getIcon() {
        Maybe<Drawable> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ogc.OgcVSWebActivityBehavior.getIcon.1
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter<Drawable> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Disposable disposableSubscribe = LiveImageUtils.LJIIJ(OgcVSWebActivityBehavior.this.e).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(emitter, (MaybeEmitter<Drawable>) 635), 394), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(emitter, (MaybeEmitter<Drawable>) 636), 394));
                List<Disposable> list = OgcVSWebActivityBehavior.this.i;
                Intrinsics.checkNotNull(disposableSubscribe);
                ((ArrayList) list).add(disposableSubscribe);
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create(...)");
        return maybeCreate;
    }

    @Override // X.InterfaceC1702206en
    public final Maybe<String> getTitle() {
        Maybe<String> maybeJust = Maybe.just("活动");
        Intrinsics.checkNotNullExpressionValue(maybeJust, "just(...)");
        return maybeJust;
    }

    @Override // com.bytedance.android.uicomponent.DebouncingOnClickListener
    public final void LIZ(View view) {
        Integer num;
        String str;
        if (view == null) {
            return;
        }
        Integer num2 = this.f;
        if (((num2 != null && num2.intValue() == 1) || ((num = this.f) != null && num.intValue() == 2)) && AnonymousClass0701.LJIIZILJ().isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11acfd);
            return;
        }
        Uri uri = Uri.parse(new UrlBuilder(this.d).build());
        C18479075m c18479075mLIZ = C1724606iP.LIZ();
        Context context = view.getContext();
        Intrinsics.checkNotNull(uri);
        c18479075mLIZ.handleSchema(context, uri);
        Pair[] pairArr = new Pair[1];
        if (!this.h) {
            str = "toolbar";
        } else {
            str = "more";
        }
        pairArr[0] = TuplesKt.to("vs_scene_source", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ogc_icon_click", MapsKt__MapsKt.mutableMapOf(pairArr), C274780Aj3.class, IRoom.class);
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        View view;
        C07JV c07jvLJIJI;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epLJJJLL;
        InterfaceC1473450oKy<IconBubbleCommand> value;
        Intrinsics.checkNotNullParameter(command, "command");
        if ((command instanceof C1815506x4) && ((C1815506x4) command).LIZ) {
            C1673506aA.LIZJ().LIZJ((OgcVSWebActivityBehavior) this.n.getValue(), ToolbarButton.VS_ACTIVITY_ONE);
        }
        DataCenter dataCenter = this.j;
        if (dataCenter != null && (view = this.k) != null && (command instanceof IconBubbleCommand) && (c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null)) != null) {
            InterfaceC1712106gO interfaceC1712106gOLJJI = AnonymousClass0701.LJJI();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ToolbarBubble toolbarBubbleM4 = interfaceC1712106gOLJJI.M4(context, view);
            if (toolbarBubbleM4 != null && (interfaceC1702406epLJJJLL = c07jvLJIJI.LJJJLL()) != null && (value = interfaceC1702406epLJJJLL.getValue()) != null) {
                value.cf0(command, ((IconBubbleCommand) command).LJIIIZ, toolbarBubbleM4, new ALambdaS528S0200000_3(this, view, 24));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "vote_icon"
            boolean r0 = android.text.TextUtils.equals(r7, r0)
            if (r0 == 0) goto L96
            java.lang.Integer r0 = r6.f
            if (r0 == 0) goto L96
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L96
            android.view.View r0 = r6.l
            if (r0 == 0) goto L96
            com.bytedance.android.live.api.IImageModel r0 = r6.g
            if (r0 == 0) goto L96
            java.util.List r0 = r0.getUrls()
            r4 = 0
            if (r0 == 0) goto L96
            int r0 = r0.size()
            if (r0 <= 0) goto L96
            android.view.View r1 = r6.l
            boolean r0 = r1 instanceof android.widget.FrameLayout
            r5 = 0
            if (r0 == 0) goto L9b
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L9b
            int r0 = r1.getChildCount()
            if (r0 <= 0) goto L9b
            android.view.View r1 = r6.l
            boolean r0 = r1 instanceof android.widget.FrameLayout
            if (r0 == 0) goto L99
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L99
            android.view.View r0 = r1.getChildAt(r4)
        L47:
            boolean r0 = r0 instanceof com.bytedance.android.live.core.widget.HSImageView
            if (r0 == 0) goto L9b
            android.view.View r1 = r6.l
            boolean r0 = r1 instanceof android.widget.FrameLayout
            if (r0 == 0) goto L97
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L97
            android.view.View r3 = r1.getChildAt(r4)
        L59:
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.core.widget.HSImageView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.bytedance.android.live.core.widget.HSImageView r3 = (com.bytedance.android.live.core.widget.HSImageView) r3
        L60:
            android.graphics.drawable.Drawable r0 = r6.f6386m
            if (r0 != 0) goto L6e
            android.view.View r0 = r6.l
            if (r0 == 0) goto L6c
            android.graphics.drawable.Drawable r5 = r0.getBackground()
        L6c:
            r6.f6386m = r5
        L6e:
            r3.setVisibility(r4)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            com.bytedance.android.live.api.IImageModel r0 = r6.g
            java.util.List r0 = r0.getUrls()
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            r1.setUri(r0)
            r1.setAutoPlayAnimations(r4)
            X.06x5 r0 = new X.06x5
            r0.<init>()
            r1.setControllerListener(r0)
            com.facebook.drawee.controller.AbstractDraweeController r0 = r1.build()
            r3.setController(r0)
        L96:
            return
        L97:
            r3 = r5
            goto L59
        L99:
            r0 = r5
            goto L47
        L9b:
            com.bytedance.android.live.core.widget.HSImageView r3 = new com.bytedance.android.live.core.widget.HSImageView
            android.view.View r0 = r6.l
            if (r0 == 0) goto Ld0
            android.content.Context r0 = r0.getContext()
        La5:
            r3.<init>(r0)
            android.view.View r1 = r6.l
            boolean r0 = r1 instanceof android.widget.FrameLayout
            if (r0 == 0) goto Lb5
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto Lb5
            r1.addView(r3, r4)
        Lb5:
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            r1 = 1115947008(0x42840000, float:66.0)
            int r0 = X.C1621630sBy.LIZJ(r1)
            r2.height = r0
            int r0 = X.C1621630sBy.LIZJ(r1)
            r2.width = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            r0 = 17
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIIIZ(r3, r0)
            goto L60
        Ld0:
            r0 = r5
            goto La5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ogc.OgcVSWebActivityBehavior.onEvent(java.lang.String):void");
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.j = null;
        this.k = null;
        Iterator<Disposable> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.j = dataCenter;
        this.k = view;
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        if (this.h || C1673506aA.LJFF().LJIJJLI(ToolbarButton.VS_ACTIVITY_ONE)) {
            Pair[] pairArr = new Pair[1];
            if (!this.h) {
                str = "toolbar";
            } else {
                str = "more";
            }
            pairArr[0] = TuplesKt.to("vs_scene_source", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_ogc_icon_show", MapsKt__MapsKt.mutableMapOf(pairArr), C274780Aj3.class, IRoom.class);
        }
        View view2 = this.k;
        if (view2 != null) {
            view2.setContentDescription(getTitle().toString());
        }
        getIcon().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 638), 394), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(412), 394));
        Disposable disposableLJII = AnonymousClass0701.LJFF().LJII(new ALambdaS887S0100000_3(this, 637));
        if (disposableLJII != null) {
            ((ArrayList) this.i).add(disposableLJII);
        }
    }

    public OgcVSWebActivityBehavior(String str, IImageModel iImageModel, Integer num, IImageModel iImageModel2, boolean z) {
        super(0);
        this.d = str;
        this.e = iImageModel;
        this.f = num;
        this.g = iImageModel2;
        this.h = z;
        this.i = new ArrayList();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 288));
    }
}
