package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C575900MbZ extends AbstractC576280McB {
    public static final /* synthetic */ int j = 0;
    public C0MZJ i;

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        View view;
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        super.LJFF();
        View view2 = this.d;
        if (view2 != null) {
            this.i = new C0MZJ(view2);
        }
        if (ABIMExperienceOptPart1.LJFF() && (view = this.d) != null && (draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3)) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
            genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadius(ABIMExperienceOptPart1.LJIIL()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    @Override // X.AbstractC576280McB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575900MbZ.LJIILIIL():void");
    }

    public Pair<Integer, Integer> LJIL(RefMsgHint refMsgHint) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        int i = C558920LpH.LIZ;
        return MediaViewSizeHelper.LJFF(refMsgHint);
    }

    public final void LJIJJ(RefMsgHint refMsgHint) {
        Message currentMsg;
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            C1732790v5G.LIZ.getClass();
            if (!TextUtils.isEmpty(C1732790v5G.LJ(currentMsg))) {
                String strLJ = C1732790v5G.LJ(currentMsg);
                if (strLJ == null) {
                    strLJ = "";
                }
                refMsgHint.setContent(strLJ);
            }
            C0MZL c0mzlGenerateCoverUrlModelWrapper = refMsgHint.generateCoverUrlModelWrapper(currentMsg, null);
            if (c0mzlGenerateCoverUrlModelWrapper == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("coverUrlModelRefWrapper is null when mediaSireCell updateRef");
                sb.append(" msg->");
                sb.append(currentMsg);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            c0mzlGenerateCoverUrlModelWrapper.LJFF = false;
            LJIJJLI(c0mzlGenerateCoverUrlModelWrapper, LJIL(refMsgHint));
        }
    }

    public void LJIJJLI(C0MZL urlModelWrapper, Pair<Integer, Integer> targetSize) {
        Intrinsics.checkNotNullParameter(urlModelWrapper, "urlModelWrapper");
        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
        C0MZJ c0mzj = this.i;
        if (c0mzj != null) {
            c0mzj.LIZ(urlModelWrapper, targetSize.getFirst().intValue(), targetSize.getSecond().intValue(), "MediaSireCell", false, null, null, null, null);
        }
    }

    @Override // X.AbstractC576280McB
    public void LIZ(final RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        final Message currentMsg;
        String conversationId;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        int refMsgType = refMsgHint.getRefMsgType();
        if (refMsgType != 141 && refMsgType != 153) {
            LJIJJ(refMsgHint);
            return;
        }
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 == null || (currentMsg = interfaceC576170Mc0.getCurrentMsg()) == null) {
            return;
        }
        C1732790v5G.LIZ.getClass();
        if (!TextUtils.isEmpty(C1732790v5G.LJ(currentMsg))) {
            String strLJ = C1732790v5G.LJ(currentMsg);
            if (strLJ == null) {
                strLJ = "";
            }
            refMsgHint.setContent(strLJ);
        }
        long refMsgId = refMsgHint.getRefMsgId();
        Message currentMsg2 = refMsgHint.getCurrentMsg();
        if (currentMsg2 != null) {
            conversationId = currentMsg2.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (refMsgId > 0 && !TextUtils.isEmpty(conversationId) && conversationLJII != null) {
            LJIJJ(refMsgHint);
            C1745320vPT.LIZ().LJFF(refMsgId, conversationLJII, new IRequestListener<Message>() { // from class: X.0MbX
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Long lValueOf;
                    RefMsgHint refMsgHint2 = refMsgHint;
                    Long lValueOf2 = null;
                    if (refMsgHint2 != null) {
                        lValueOf = Long.valueOf(refMsgHint2.getRefMsgId());
                    } else {
                        lValueOf = null;
                    }
                    RefMsgHint refMsgHint3 = this.g;
                    if (refMsgHint3 != null) {
                        lValueOf2 = Long.valueOf(refMsgHint3.getRefMsgId());
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                        this.LJIJJ(refMsgHint);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    Long lValueOf;
                    Message message2 = message;
                    RefMsgHint refMsgHint2 = refMsgHint;
                    Long lValueOf2 = null;
                    if (refMsgHint2 != null) {
                        lValueOf = Long.valueOf(refMsgHint2.getRefMsgId());
                    } else {
                        lValueOf = null;
                    }
                    RefMsgHint refMsgHint3 = this.g;
                    if (refMsgHint3 != null) {
                        lValueOf2 = Long.valueOf(refMsgHint3.getRefMsgId());
                    }
                    if (Intrinsics.areEqual(lValueOf, lValueOf2) && message2 != null) {
                        RefMsgHint refMsgHint4 = refMsgHint;
                        Message message3 = currentMsg;
                        C575900MbZ c575900MbZ = this;
                        C0MZL c0mzlGenerateCoverUrlModelWrapper = refMsgHint4.generateCoverUrlModelWrapper(message3, C1754270vdu.LIZIZ().LJLIL(message2, true));
                        if (c0mzlGenerateCoverUrlModelWrapper == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("coverUrlModelRefWrapper is null when mediaSireCell updateRef");
                            sb.append(" msg->");
                            sb.append(message3);
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                            return;
                        }
                        c0mzlGenerateCoverUrlModelWrapper.LJFF = false;
                        int i = C558920LpH.LIZ;
                        Pair<Integer, Integer> pairLJFF = MediaViewSizeHelper.LJFF(refMsgHint4);
                        C0MZJ c0mzj = c575900MbZ.i;
                        if (c0mzj == null) {
                            return;
                        }
                        c0mzj.LIZ(c0mzlGenerateCoverUrlModelWrapper, pairLJFF.getFirst().intValue(), pairLJFF.getSecond().intValue(), "MediaSireCell", false, null, null, null, null);
                    }
                }
            });
        } else {
            LJIJJ(refMsgHint);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575900MbZ(ViewGroup parentView, int i, int i2) {
        super(parentView, i, i2);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }
}
