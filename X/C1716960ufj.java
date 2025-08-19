package X;

import Y.ACListenerS45S0100000_8;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ufj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1716960ufj extends AbstractC1716970ufk implements InterfaceC1716930ufg {
    public static final Set<Integer> o = SetsKt__SetsJVMKt.setOf(150);
    public final boolean d;
    public final Function0<Unit> e;
    public final Function0<Unit> f;
    public final Function1<? super C1716960ufj, Unit> g;
    public final ImageView h;
    public boolean i;
    public Message j;
    public SmartImageView k;
    public UrlModel l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3703m;
    public boolean n;

    @Override // X.InterfaceC1716930ufg
    public final ExternalRefInfo getExternalRef() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public boolean onMsgAwemeStatusChange(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public void updateByCurMsg() {
    }

    @Override // X.InterfaceC1716930ufg
    public final View getContainerView() {
        return this.a;
    }

    @Override // X.InterfaceC1716930ufg
    public final View getDividerLine() {
        return this.b;
    }

    @Override // X.InterfaceC1716930ufg
    public final Message getRefMsg() {
        return this.j;
    }

    @Override // X.InterfaceC1716930ufg
    public final void panelClear() {
        LIZJ();
    }

    @Override // X.InterfaceC1716930ufg
    public final void hideNow() {
        this.a.setVisibility(8);
    }

    @Override // X.InterfaceC1716930ufg
    public final void showNow() {
        this.a.setVisibility(0);
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZJ() {
        this.a.setVisibility(8);
        this.c.setText("");
        this.j = null;
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean hasContent() {
        if (this.j == null) {
            return false;
        }
        CharSequence text = this.c.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0) {
            return false;
        }
        return true;
    }

    public final Map<String, String> LIZLLL() {
        String localPoster;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BaseContent baseContentLIZ = C576640Mcl.LIZ(this.j);
        if (baseContentLIZ instanceof StoryPictureContent) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) baseContentLIZ;
            String picturePath = storyPictureContent.getPicturePath(this.j);
            if (picturePath != null) {
                linkedHashMap.put("ext_picture_local_path", picturePath);
            }
            String compressPath = storyPictureContent.getCompressPath(this.j);
            if (compressPath != null) {
                linkedHashMap.put("ext_picture_local_compress_path", compressPath);
            }
        } else if ((baseContentLIZ instanceof StoryVideoContent) && (localPoster = ((StoryVideoContent) baseContentLIZ).getLocalPoster()) != null) {
            linkedHashMap.put("ext_picture_local_path", localPoster);
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1716930ufg
    public final void onActivateStatusChange(boolean z) {
        this.i = z;
        LIZIZ(!z);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgCracking(Message message) {
        return LJI(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgDeleted(Message message) {
        return LJI(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgEdited(Message message) {
        return LJI(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgHidden(Message message) {
        return LJI(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgReCalled(Message message) {
        return LJI(message);
    }

    public final boolean LJI(Message message) {
        Message message2;
        if (message == null || (message2 = this.j) == null || message2.getMsgId() != message.getMsgId()) {
            return false;
        }
        LIZJ();
        return true;
    }

    public final MsgRefInfoWrapper LJ(int... extraType) {
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        Message message = this.j;
        if (message == null) {
            return null;
        }
        if (!ImRefMsgUIOptExp.LIZ() && o.contains(Integer.valueOf(message.getMsgType())) && !ArraysKt___ArraysKt.contains(extraType, message.getMsgType())) {
            return null;
        }
        C1717080ufv c1717080ufv = MsgRefInfoWrapper.Companion;
        ReferenceInfo referenceInfoLIZ = C576740Mcv.LIZ(message, this.d);
        c1717080ufv.getClass();
        return C1717080ufv.LIZJ(referenceInfoLIZ);
    }

    @Override // X.InterfaceC1716930ufg
    public final void bindView(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Message) {
            this.a.setVisibility(0);
            Message message = (Message) value;
            if (CommonExtKt.LJJJLL(message)) {
                LIZJ();
                return;
            }
            this.j = message;
            LJII(message, C576740Mcv.LIZIZ(message, this.d));
            Function0<Unit> function0 = this.f;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final String LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C539450Kyy.LIZLLL(msg) && C539450Kyy.LIZJ(msg)) {
            int msgType = msg.getMsgType();
            if (msgType != 91) {
                if (msgType != 92) {
                    if (msgType == 104) {
                        return this.a.getContext().getString(R.string.__res_0x7f1145af);
                    }
                    return null;
                }
                return this.a.getContext().getString(R.string.__res_0x7f1145b1);
            }
            return this.a.getContext().getString(R.string.__res_0x7f1145a4);
        }
        return null;
    }

    public void LIZIZ(boolean z) {
        GenericDraweeHierarchy hierarchy;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (!C1865790yXm.LJIILJJIL()) {
            z = false;
        }
        this.n = z;
        this.b.setBackgroundResource(R.drawable.im_bg_ref_msg_line_opt);
        DmtTextView dmtTextView = this.c;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060198));
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.im_ic_ref_msg_icon);
        }
        UrlModel urlModel = this.l;
        SmartImageView smartImageView = this.k;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        if (urlModel != null) {
            SmartImageView smartImageView2 = this.k;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
            }
            SmartImageView smartImageView3 = this.k;
            if (smartImageView3 != null && (hierarchy = smartImageView3.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                Intrinsics.checkNotNullExpressionValue(this.a.getContext(), "getContext(...)");
                roundingParams.setCornersRadius(ZoomUtils.LJI(r1, 4));
                if (this.n) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                }
                roundingParams.setOverlayColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                hierarchy.setRoundingParams(roundingParams);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.k);
            c555440Ljf.LIZ.setAutoPlayAnimations(true);
            c555440Ljf.LIZ("cause_RefMsgPanel4InputView");
            c555440Ljf.LIZ.setUrlModel(urlModel);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }

    public void LJII(Message msg, RefMsgHint refMsgHint) {
        String strRelease;
        String strLJJZZI;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        boolean z = !this.i;
        String strLIZIZ = null;
        if (C1709040uSx.LJIILL(msg)) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
            if (conversationLJII != null && (strLJJZZI = ConversationExtKt.LJJZZI(conversationLJII)) != null) {
                strLIZIZ = strLJJZZI;
            } else {
                strLIZIZ = C1729720v0J.LIZIZ(refMsgHint, msg.getConversationId(), null);
            }
        } else if (!msg.isConsultChat().booleanValue()) {
            strLIZIZ = C1729720v0J.LIZIZ(refMsgHint, msg.getConversationId(), null);
        }
        String strLJFF = LJFF(msg);
        String str = "";
        if (strLJFF == null) {
            String content = refMsgHint.getContent();
            if (content == null) {
                content = "";
            }
            String nickname = refMsgHint.getNickname();
            if (nickname == null) {
                nickname = "";
            }
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZIZ);
                sb.append(": ");
                sb.append(content);
                strLJFF = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(nickname);
                sb2.append(": ");
                sb2.append(content);
                strLJFF = StringBuilderCache.release(sb2);
            }
        }
        C576840Md5 c576840Md5 = MessageEditManager.l;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Message message = this.j;
        c576840Md5.getClass();
        CharSequence charSequenceLIZIZ = C576840Md5.LIZIZ(context, message, strLJFF, false);
        if (charSequenceLIZIZ != null && !StringsKt__StringsKt.isBlank(charSequenceLIZIZ)) {
            this.c.setVisibility(0);
            if (ImRefMsgUIOptExp.LIZ()) {
                String content2 = refMsgHint.getContent();
                if (content2 == null) {
                    content2 = "";
                }
                String refContent = LIZ(msg, content2);
                DmtTextView dmtTextView = this.c;
                Intrinsics.checkNotNullParameter(refContent, "refContent");
                String nickname2 = refMsgHint.getNickname();
                if (nickname2 != null) {
                    str = nickname2;
                }
                if (strLIZIZ != null && strLIZIZ.length() > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strLIZIZ);
                    sb3.append(": ");
                    sb3.append(refContent);
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append(": ");
                    sb4.append(refContent);
                    strRelease = StringBuilderCache.release(sb4);
                }
                dmtTextView.setText(strRelease);
            } else {
                this.c.setText(charSequenceLIZIZ);
                if (charSequenceLIZIZ.length() <= Constants.LIZLLL) {
                    EmojiViewHelper.LJII(this.c, "RefMsgPanel.setHintContent", "other");
                }
            }
        } else {
            this.c.setVisibility(8);
        }
        LIZIZ(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716960ufj(View rootView, boolean z, Function0<Unit> function0, Function0<Unit> function02, Function1<? super C1716960ufj, Unit> function1) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.d = z;
        this.e = function0;
        this.f = function02;
        this.g = function1;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iv_close);
        this.h = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._249_res_0x7f0abcf5);
        this.f3703m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!C1865790yXm.LJIILJJIL()) {
            this.i = true;
        }
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS45S0100000_8(this, 21));
        }
        C1710470uVG.LIZ(imageView);
        C1435805cv.LIZJ(imageView, rootView.getContext().getString(R.string.__res_0x7f113e4e));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        this.c.setMaxLines(1);
    }
}
