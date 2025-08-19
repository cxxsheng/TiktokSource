package X;

import Y.ACListenerS46S0200000_34;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiPageVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734880v8d extends BigEmoticonHolder {
    public final AudioEmojiPlayView o;
    public String p;
    public final C1731230v2k q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0v2k] */
    public C1734880v8d(View itemView, EmojiChooseParams params, AbstractC1739910vGk pageVM) {
        super(itemView, params, pageVM);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        AudioEmojiPlayView audioEmojiPlayView = (AudioEmojiPlayView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tjm);
        this.o = audioEmojiPlayView;
        if (audioEmojiPlayView != null) {
            audioEmojiPlayView.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioEmojiPlayView.getContext(), R.color.__res_0x7f060198), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF168EF9"), 1);
        }
        this.q = new InterfaceC1731110v2Y() { // from class: X.0v2k
            @Override // X.InterfaceC1731110v2Y
            public final void LIZ(String str, AudioPlayStatus audioPlayStatus, Float f) {
                Intrinsics.checkNotNullParameter(audioPlayStatus, "audioPlayStatus");
                String str2 = this.LIZ.p;
                if (str2 != null && Intrinsics.areEqual(str, str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePlayStatus.uuid=");
                    sb.append(str);
                    sb.append(",audioPlayStatus=");
                    sb.append(audioPlayStatus);
                    IMLog.i(StringBuilderCache.release(sb));
                    this.LIZ.w2("onPlayNotify", audioPlayStatus, f);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder
    public final void h2(BaseEmoji baseEmoji, boolean z, AbstractC1739910vGk baseEmojiType) {
        String string;
        AudioPlayStatus audioPlayStatusLIZ;
        AudioEmojiPageVM audioEmojiPageVM;
        InterfaceC1734890v8e interfaceC1734890v8eLJIIZILJ;
        AudioEmoji audioEmoji;
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        Intrinsics.checkNotNullParameter(baseEmojiType, "baseEmojiType");
        reset();
        this.c = baseEmoji;
        this.i = baseEmojiType;
        m2(baseEmoji, baseEmojiType);
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        if (!(detailEmoji instanceof AudioEmoji) || (audioEmoji = (AudioEmoji) detailEmoji) == null || (string = audioEmoji.findPlayUUid()) == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        this.p = string;
        AudioEmojiPlayView audioEmojiPlayView = this.o;
        if (audioEmojiPlayView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(audioEmojiPlayView, new ACListenerS46S0200000_34(this, detailEmoji, 1));
            AbstractC1739910vGk abstractC1739910vGk = this.b;
            if ((abstractC1739910vGk instanceof AudioEmojiPageVM) && (audioEmojiPageVM = (AudioEmojiPageVM) abstractC1739910vGk) != null && (interfaceC1734890v8eLJIIZILJ = audioEmojiPageVM.LJIIZILJ()) != null) {
                audioPlayStatusLIZ = interfaceC1734890v8eLJIIZILJ.LIZ(this.p);
            } else {
                audioPlayStatusLIZ = null;
            }
            w2("bind", audioPlayStatusLIZ, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w2(java.lang.String r6, com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus r7, java.lang.Float r8) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.emoji.base.BaseEmoji r0 = r5.c
            r1 = 0
            if (r0 == 0) goto L9
            com.ss.android.ugc.aweme.emoji.model.Emoji r1 = r0.getDetailEmoji()
        L9:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.emoji.model.AudioEmoji
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.emoji.model.AudioEmoji r1 = (com.ss.android.ugc.aweme.emoji.model.AudioEmoji) r1
            r3 = 0
            if (r1 == 0) goto L21
            java.lang.Long r0 = r1.getVoiceDuration()
            if (r0 == 0) goto L21
            long r0 = r0.longValue()
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L23
        L21:
            r0 = 10000(0x2710, double:4.9407E-320)
        L23:
            if (r7 == 0) goto L30
            int[] r3 = X.C1750920vYV.LIZ
            int r2 = r7.ordinal()
            r2 = r3[r2]
            switch(r2) {
                case 1: goto L4b;
                case 2: goto L4b;
                case 3: goto L4b;
                case 4: goto L4c;
                case 5: goto L54;
                case 6: goto L7b;
                case 7: goto L7b;
                case 8: goto L7b;
                case 9: goto L7b;
                default: goto L30;
            }
        L30:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "from:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " not handle,playStatus="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
        L4b:
            return
        L4c:
            com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView r2 = r5.o
            if (r2 == 0) goto L4b
            r2.LIZJ(r0)
            return
        L54:
            com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView r2 = r5.o
            if (r2 == 0) goto L60
            boolean r3 = r2.LIZ()
            r2 = 1
            if (r3 != r2) goto L60
            return
        L60:
            java.lang.String r2 = "notify progress but view not start, call startPlay"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r2)
            float r3 = (float) r0
            if (r8 == 0) goto L79
            float r1 = r8.floatValue()
        L6c:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            float r3 = r3 * r0
            com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView r2 = r5.o
            if (r2 == 0) goto L4b
            long r0 = (long) r3
            r2.LIZJ(r0)
            return
        L79:
            r1 = 0
            goto L6c
        L7b:
            com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView r2 = r5.o
            if (r2 == 0) goto L4b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updatePlayStatus-"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZLLL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1734880v8d.w2(java.lang.String, com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus, java.lang.Float):void");
    }
}
