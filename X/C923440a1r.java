package X;

import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.ContentTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.NoPriority;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923440a1r extends AbstractC916820ZrB {

    /* renamed from: t, reason: collision with root package name */
    public MentionTextView f2707t;
    public Aweme u;
    public Room v;
    public final IAdSupportService w = LiveAdSupportService.LJIJ();
    public final C923460a1t x = C923460a1t.a;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewTitleWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id._2l__res_0x7f0ab9fb;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return NoPriority.NO_PRIORITY;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJ;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        MentionTextView mentionTextView;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xow);
        } else {
            mentionTextView = null;
        }
        this.f2707t = mentionTextView;
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZxZ
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "LivePreviewTitleWidget";
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
            @Override // X.InterfaceC921980ZzV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.os.Bundle r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.util.List<java.lang.String> r0 = X.C909400ZfD.LIZ
                    android.os.Bundle r2 = new android.os.Bundle
                    r2.<init>()
                    com.ss.android.ugc.aweme.mute.api.IMuteModeService r0 = com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl.LJJ()
                    if (r0 == 0) goto L2c
                    boolean r1 = r0.LIZIZ()
                    r0 = 1
                    if (r1 != r0) goto L2c
                L19:
                    java.lang.String r1 = "is_silence_mode"
                    if (r0 == 0) goto L26
                    java.lang.String r0 = "1"
                    r2.putString(r1, r0)
                L22:
                    X.C909400ZfD.LIZ(r4, r2)
                    return
                L26:
                    java.lang.String r0 = "0"
                    r2.putString(r1, r0)
                    goto L22
                L2c:
                    r0 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C920780ZxZ.LIZ(android.os.Bundle):void");
            }
        });
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(0.0f);
        }
        MentionTextView mentionTextView = this.f2707t;
        if (mentionTextView != null) {
            mentionTextView.setAlpha(1.0f);
        }
        MentionTextView mentionTextView2 = this.f2707t;
        if (mentionTextView2 != null) {
            mentionTextView2.setTranslationY(0.0f);
        }
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ViewGroup viewGroup;
        super.ti();
        this.u = null;
        this.v = null;
        EventBusWrapper.unregister(this);
        String wsMethod = MessageType.ROOM_STATS.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
        pi(wsMethod, this.x);
        if (LiveFeedHWLayerOpt.LIZLLL() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(0, null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d4  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r15) {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C923440a1r.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    public final List zi(List list, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ContentTag contentTag = (ContentTag) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" #");
            sb.append(contentTag.getText());
            String strRelease = StringBuilderCache.release(sb);
            int length = spannableStringBuilder.length() + 1;
            int length2 = strRelease.length() + length;
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            textExtraStruct.setStart(length);
            textExtraStruct.setEnd(length2);
            textExtraStruct.setType(65288);
            textExtraStruct.setHashTagName(contentTag.getText());
            arrayList.add(textExtraStruct);
            spannableStringBuilder.append((CharSequence) strRelease);
        }
        MentionTextView mentionTextView = this.f2707t;
        if (mentionTextView != null) {
            mentionTextView.setText(spannableStringBuilder);
        }
        return arrayList;
    }
}
