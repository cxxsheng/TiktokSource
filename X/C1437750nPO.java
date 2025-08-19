package X;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.soundeffect.HollowCircleProgressView;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.livesdk.popup.LiveRepelPopupRegion;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437750nPO extends RecyclerView.Adapter<C1437760nPP> implements InterfaceC1425230n5C, WeakHandler.IHandler {
    public final LiveEffectContextFactoryDelegate$Type a;
    public Context b;
    public final LiveSoundEffectHelper c;
    public List<Sticker> d;
    public final int e;
    public final WeakHandler f;
    public int g;
    public C1438090nPw h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // X.InterfaceC1425230n5C
    public final void LIZLLL() {
        ToastUtil.centerToast(R.string.__res_0x7f1195ed);
        notifyDataSetChanged();
    }

    public final Sticker LLLLIL() {
        int size = this.d.size();
        int i = this.g;
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectIndex illegal, index:");
        sb.append(this.g);
        sb.append(",length = ");
        sb.append(this.d.size());
        ALogger.e("LiveSoundAdapter", StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            C1438090nPw c1438090nPw = this.h;
            if (c1438090nPw != null) {
                c1438090nPw.LIZLLL();
            }
            this.h = null;
        }
    }

    @Override // X.InterfaceC1425230n5C
    public final void LIZIZ(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Sticker.Companion.getClass();
        C1434770nKa.LIZ(sticker, null);
        int size = this.d.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Sticker sticker2 = this.d.get(i);
                Sticker.Companion.getClass();
                if (C1434770nKa.LIZ(sticker, sticker2)) {
                    this.d.set(i, sticker);
                    if (i >= 0) {
                        notifyItemChanged(i);
                        LLLLJI(this.d.get(i), true);
                        return;
                    }
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("soundItemList:ArrayIndexOutOfBounds,length = ");
        sb.append(this.d.size());
        sb.append(", index = ");
        sb.append(i);
        sb.append(", stickerId = ");
        sb.append(sticker.getId());
        ALogger.e("LiveSoundAdapter", StringBuilderCache.release(sb));
    }

    public final void LLLLL(C1437760nPP c1437760nPP) {
        QmiHandler.removeMessages2(this.f, 0);
        C1438090nPw c1438090nPw = this.h;
        if (c1438090nPw != null) {
            c1438090nPw.LIZLLL();
        }
        this.h = null;
        Context context = this.b;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        C1438090nPw c1438090nPwLIZ = C1438080nPv.LIZ(context, LiveRepelPopupRegion.ROOM_BOTTOM);
        c1438090nPwLIZ.d = null;
        c1438090nPwLIZ.e = R.layout.__res_0x7f0d3b2c;
        c1438090nPwLIZ.l = true;
        c1438090nPwLIZ.LIZ();
        this.h = c1438090nPwLIZ;
        c1438090nPwLIZ.LJIIIIZZ(c1437760nPP.i, 1, 3, -C1621630sBy.LIZJ(55.0f), 0);
        Message message = new Message();
        message.what = 0;
        this.f.sendMessageDelayed(message, PageSessionHandleDelay.DEFAULT);
    }

    @Override // X.InterfaceC1425230n5C
    public final void LJLJJLL(int i, C1437760nPP c1437760nPP) {
        HollowCircleProgressView hollowCircleProgressView;
        if (c1437760nPP != null && (hollowCircleProgressView = c1437760nPP.f) != null) {
            hollowCircleProgressView.setProgress(i);
        }
    }

    public final void LLLLJI(Sticker sticker, boolean z) {
        LiveSoundEffectHelper liveSoundEffectHelper = this.c;
        if (liveSoundEffectHelper != null) {
            liveSoundEffectHelper.LIZLLL(sticker, z);
        }
        if (z) {
            notifyDataSetChanged();
        }
    }

    public C1437750nPO(LiveSoundEffectHelper liveSoundEffectHelper, LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        this.c = liveSoundEffectHelper;
        this.d = new ArrayList();
        this.e = R.layout.__res_0x7f0d3b22;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveSoundAdapter_<init>_mHandler");
        this.f = weakHandler;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), this.e, view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1437760nPP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r7, int r8) {
        /*
            r6 = this;
            X.0nPP r7 = (X.C1437760nPP) r7
            java.lang.String r0 = "viewholer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r6.d
            java.lang.Object r4 = r0.get(r8)
            com.bytedance.android.livesdkapi.depend.model.Sticker r4 = (com.bytedance.android.livesdkapi.depend.model.Sticker) r4
            X.0odS r0 = r4.getIcon()
            r3 = 0
            if (r0 == 0) goto L1f
            android.widget.ImageView r1 = r7.a
            com.bytedance.android.live.api.IImageModel r0 = r0.LJ()
            com.bytedance.android.live.core.utils.ImageUtil.LJ(r1, r0, r3)
        L1f:
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r2 = r6.a
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r1 = "live_take_voice_show"
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            X.C1425140n53.LIZIZ(r4, r1, r2, r0)
            android.widget.TextView r1 = r7.g
            java.lang.String r0 = r4.getName()
            r1.setText(r0)
            boolean r0 = r4.isDownloaded()
            r5 = 8
            if (r0 == 0) goto Lcd
            android.view.View r0 = r7.e
            r0.setVisibility(r5)
            com.bytedance.android.live.effect.soundeffect.HollowCircleProgressView r0 = r7.f
            r0.setVisibility(r5)
        L4b:
            com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper r0 = r6.c
            if (r0 == 0) goto L60
            boolean r1 = com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper.LIZ(r4)
            r0 = 1
            if (r1 != r0) goto L60
            android.view.View r0 = r7.e
            r0.setVisibility(r5)
            com.bytedance.android.live.effect.soundeffect.HollowCircleProgressView r0 = r7.f
            r0.setVisibility(r5)
        L60:
            X.0nKa r1 = com.bytedance.android.livesdkapi.depend.model.Sticker.Companion
            com.bytedance.android.livesdkapi.depend.model.Sticker r0 = r6.LLLLIL()
            r1.getClass()
            boolean r2 = X.C1434770nKa.LIZ(r0, r4)
            android.widget.TextView r1 = r7.g
            if (r2 == 0) goto Lc9
            r0 = 2131108557(0x7f0622cd, float:1.7829725E38)
        L74:
            int r0 = X.C1621630sBy.LJ(r0)
            r1.setTextColor(r0)
            android.view.View r0 = r7.c
            if (r2 == 0) goto L80
            r5 = 0
        L80:
            r0.setVisibility(r5)
            X.0nPQ r2 = new X.0nPQ
            r2.<init>()
            java.util.List r0 = r4.getTags()
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
            if (r0 != 0) goto La1
            java.util.List r1 = r4.getTags()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "new"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto La4
        La1:
            r2.onTagNeedNotUpdate()
        La4:
            android.view.View r2 = r7.b
            Y.ACListenerS42S0200000_30 r1 = new Y.ACListenerS42S0200000_30
            r0 = 10
            r1.<init>(r6, r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.view.View r1 = r7.b
            X.0nPN r0 = new X.0nPN
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(r1, r0)
            android.view.View r2 = r7.b
            Y.ATListenerS452S0200000_30 r1 = new Y.ATListenerS452S0200000_30
            r0 = 0
            r1.<init>(r7, r6, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r2, r1)
            r7.setIsRecyclable(r3)
            return
        Lc9:
            r0 = 2131108608(0x7f062300, float:1.7829828E38)
            goto L74
        Lcd:
            android.view.View r0 = r7.e
            r0.setVisibility(r3)
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1437750nPO.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
