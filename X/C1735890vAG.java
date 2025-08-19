package X;

import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.danmuemoji.DanmuEmojiAnimateView;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735890vAG extends ExViewStub implements InterfaceC1725340utF<C1725010usi> {
    public DanmuEmojiAnimateView a;
    public final Set<InterfaceC569380MEr> b;
    public boolean c;
    public final String d;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1763;
    }

    @Override // X.InterfaceC1725340utF
    public final String getTag() {
        return this.d;
    }

    @Override // X.InterfaceC1725340utF
    public final void stop() {
        if (hasInflate()) {
            DanmuEmojiAnimateView danmuEmojiAnimateView = this.a;
            if (danmuEmojiAnimateView != null) {
                danmuEmojiAnimateView.LIZ();
            }
            LIZJ(true);
        }
    }

    @Override // X.InterfaceC1725340utF
    public final boolean LIZIZ(InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source instanceof C1725010usi;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        DanmuEmojiAnimateView danmuEmojiAnimateView;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (parentView instanceof DanmuEmojiAnimateView) {
            danmuEmojiAnimateView = (DanmuEmojiAnimateView) parentView;
        } else {
            danmuEmojiAnimateView = null;
        }
        this.a = danmuEmojiAnimateView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1735890vAG(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.b = new LinkedHashSet();
        this.d = "DanmuEmojiAnimatePlayer";
    }

    public final void LIZJ(boolean z) {
        if (this.c) {
            this.c = false;
            Iterator<InterfaceC569380MEr> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(true);
            }
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        DanmuEmojiAnimateView danmuEmojiAnimateView = this.a;
        if (danmuEmojiAnimateView != null) {
            danmuEmojiAnimateView.LIZ();
        }
        LIZJ(true);
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    @Override // X.InterfaceC1725340utF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC1725230ut4 r10, boolean r11) {
        /*
            r9 = this;
            r7 = r10
            X.0usi r7 = (X.C1725010usi) r7
            java.lang.String r0 = "t"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager r2 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.a
            r1 = 14
            java.lang.String r0 = "danmaku_emoji"
            r6 = 0
            com.ss.android.ugc.aweme.im.service.model.IBusinessData r5 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.LJIIJ(r2, r0, r6, r1)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji r5 = (com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji) r5
            if (r5 != 0) goto L23
        L1b:
            com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSettingData r0 = com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting.LIZ()
            com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji r5 = r0.getBackupData()
        L23:
            com.bytedance.im.core.model.Message r2 = r7.LIZ
            r3 = 1
            if (r2 == 0) goto Lcb
            java.lang.Object r1 = r2.getContentObj()
            if (r1 != 0) goto L36
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r2, r3)
        L36:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent
            if (r0 != 0) goto L3b
            r1 = r6
        L3b:
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent) r1
            if (r1 == 0) goto Lcb
            java.lang.String r4 = r1.danmakuId
        L41:
            com.bytedance.im.core.model.Message r2 = r7.LIZ
            if (r2 == 0) goto Lc9
            java.lang.Object r1 = r2.getContentObj()
            if (r1 != 0) goto L53
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r2, r3)
        L53:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent
            if (r0 != 0) goto L58
            r1 = r6
        L58:
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent) r1
            if (r1 == 0) goto Lc9
            java.lang.String r1 = r1.danmakuText
        L5e:
            if (r5 == 0) goto Lc8
            java.util.List r0 = r5.getBackgroundImageList()
            if (r0 == 0) goto Lc8
            java.util.Iterator r3 = r0.iterator()
        L6a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.emoji.bean.BackgroundImage r0 = (com.ss.android.ugc.aweme.emoji.bean.BackgroundImage) r0
            java.lang.String r0 = r0.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L6a
            r6 = r2
        L82:
            com.ss.android.ugc.aweme.emoji.bean.BackgroundImage r6 = (com.ss.android.ugc.aweme.emoji.bean.BackgroundImage) r6
            if (r6 == 0) goto Lc8
            r3 = r9
            r3.tryInflate()
            android.view.View r0 = r3.getParentView()
            if (r0 == 0) goto Lc8
            android.view.View r0 = r0.getRootView()
            if (r0 == 0) goto Lc8
            int r4 = r0.getWidth()
            android.view.View r0 = r3.getParentView()
            if (r0 == 0) goto Lc8
            android.view.View r0 = r0.getRootView()
            if (r0 == 0) goto Lc8
            int r5 = r0.getHeight()
            int r0 = com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LIZ
            android.view.View r0 = r3.getParentView()
            if (r0 == 0) goto Lb8
            android.content.Context r0 = r0.getContext()
            if (r0 != 0) goto Lbc
        Lb8:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
        Lbc:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.jvm.internal.ALambdaS5S0302000_34 r2 = new kotlin.jvm.internal.ALambdaS5S0302000_34
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil.LJ(r6, r1, r0, r4, r2)
        Lc8:
            return
        Lc9:
            r1 = r6
            goto L5e
        Lcb:
            r4 = r6
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1735890vAG.LIZ(X.0ut4, boolean):void");
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}
