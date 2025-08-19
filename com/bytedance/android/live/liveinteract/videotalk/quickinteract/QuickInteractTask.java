package com.bytedance.android.live.liveinteract.videotalk.quickinteract;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class QuickInteractTask {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public final String LIZLLL;
    public final IImageModel LJ;
    public CharSequence LJFF;
    public final int LJI;
    public final Source LJII;
    public final boolean LJIIIIZZ;
    public final Text LJIIIZ;
    public final String LJIIJ;
    public final Integer LJIIJJI;
    public final ILinkMicQuickInteract LJIIL;

    public QuickInteractTask() {
        this(null, null, 0L, null, null, null, 0, null, false, null, null, null, null, 8191);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source Dynamic;
        public static final Source Native;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("Native", 0);
            Native = source;
            Source source2 = new Source("Dynamic", 1);
            Dynamic = source2;
            Source[] sourceArr = {source, source2};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("score: ");
        sb.append(this.LIZIZ);
        sb.append(", receive from: ");
        sb.append(this.LIZ);
        sb.append(", duration: ");
        sb.append(this.LIZJ);
        sb.append(", send from ");
        sb.append(this.LIZLLL);
        sb.append(", content: ");
        sb.append((Object) this.LJFF);
        sb.append(", type = ");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ QuickInteractTask(String str, String str2, int i, ILinkMicQuickInteract iLinkMicQuickInteract) {
        this(str, str2, i, iLinkMicQuickInteract, Source.Native);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[PHI: r7
      0x0041: PHI (r7v3 com.bytedance.android.live.api.IImageModel) = (r7v0 com.bytedance.android.live.api.IImageModel), (r7v4 com.bytedance.android.live.api.IImageModel) binds: [B:26:0x0063, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[PHI: r7 r8
      0x0051: PHI (r7v1 com.bytedance.android.live.api.IImageModel) = (r7v3 com.bytedance.android.live.api.IImageModel), (r7v4 com.bytedance.android.live.api.IImageModel) binds: [B:20:0x0042, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r8v0 java.lang.CharSequence) = (r8v2 java.lang.CharSequence), (r8v3 java.lang.CharSequence) binds: [B:20:0x0042, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public QuickInteractTask(java.lang.String r18, java.lang.String r19, int r20, com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract r21, com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask.Source r22) {
        /*
            r17 = this;
            java.lang.String r0 = "usedID"
            r2 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "score"
            r3 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "source"
            r10 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r15 = r21
            if (r15 == 0) goto L66
            long r4 = r15.getInteractCarouselDuration()
        L1d:
            java.lang.String r1 = ""
            if (r15 == 0) goto L2d
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r15.getSendGiftUser()
            if (r0 == 0) goto L2d
            java.lang.String r6 = r0.getIdString()
            if (r6 != 0) goto L2e
        L2d:
            r6 = r1
        L2e:
            r12 = 0
            if (r15 == 0) goto L62
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r15.getSendGiftUser()
            if (r0 == 0) goto L62
            com.bytedance.android.live.api.IImageModel r7 = r0.getAvatarThumb()
        L3b:
            java.lang.CharSequence r8 = r15.getInteractContent()
            if (r8 != 0) goto L51
        L41:
            r8 = r1
            if (r15 != 0) goto L51
            r13 = r12
            r14 = r12
        L46:
            r11 = 0
            r16 = 256(0x100, float:3.59E-43)
            r9 = r20
            r1 = r17
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
        L51:
            com.bytedance.android.livesdkapi.message.Text r12 = r15.getText()
            java.lang.String r13 = r15.getSchema()
            int r0 = r15.getInteractType()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            goto L46
        L62:
            r7 = r12
            if (r15 == 0) goto L41
            goto L3b
        L66:
            r4 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask.<init>(java.lang.String, java.lang.String, int, com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract, com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask$Source):void");
    }

    public QuickInteractTask(String receiveGiftUserID, String score, long j, String str, IImageModel iImageModel, CharSequence charSequence, int i, Source source, boolean z, Text text, String str2, Integer num, ILinkMicQuickInteract iLinkMicQuickInteract, int i2) {
        IImageModel iImageModel2 = iImageModel;
        int i3 = i;
        String quickInteractContent = charSequence;
        Text text2 = text;
        Source source2 = source;
        Integer num2 = num;
        String str3 = str2;
        receiveGiftUserID = (i2 & 1) != 0 ? "" : receiveGiftUserID;
        score = (i2 & 2) != 0 ? "" : score;
        j = (i2 & 4) != 0 ? 0L : j;
        String sendGiftUserID = (i2 & 8) == 0 ? str : "";
        iImageModel2 = (i2 & 16) != 0 ? null : iImageModel2;
        quickInteractContent = (i2 & 32) != 0 ? "感谢TA" : quickInteractContent;
        i3 = (i2 & 64) != 0 ? 0 : i3;
        source2 = (i2 & 128) != 0 ? Source.Native : source2;
        boolean z2 = (i2 & 256) == 0 ? z : false;
        text2 = (i2 & 512) != 0 ? null : text2;
        str3 = (i2 & 1024) != 0 ? null : str3;
        num2 = (i2 & 2048) != 0 ? -1 : num2;
        ILinkMicQuickInteract iLinkMicQuickInteract2 = (i2 & 4096) == 0 ? iLinkMicQuickInteract : null;
        Intrinsics.checkNotNullParameter(receiveGiftUserID, "receiveGiftUserID");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(sendGiftUserID, "sendGiftUserID");
        Intrinsics.checkNotNullParameter(quickInteractContent, "quickInteractContent");
        Intrinsics.checkNotNullParameter(source2, "source");
        this.LIZ = receiveGiftUserID;
        this.LIZIZ = score;
        this.LIZJ = j;
        this.LIZLLL = sendGiftUserID;
        this.LJ = iImageModel2;
        this.LJFF = quickInteractContent;
        this.LJI = i3;
        this.LJII = source2;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = text2;
        this.LJIIJ = str3;
        this.LJIIJJI = num2;
        this.LJIIL = iLinkMicQuickInteract2;
    }
}
