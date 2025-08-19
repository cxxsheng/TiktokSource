package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010860cIr implements InterfaceC1010880cIt {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Context LJ;
    public final LongPressDialogConfig LJFF;
    public final String LJI;
    public final InterfaceC1010840cIp LJII;

    @Override // X.InterfaceC1010880cIt
    public final C823780WDd LIZ() {
        int i;
        int i2 = this.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 0;
                } else {
                    i = R.drawable.__res_0x7f082a08;
                }
            } else {
                i = R.drawable.__res_0x7f082a07;
            }
        } else {
            i = R.drawable.__res_0x7f082a06;
        }
        return new C823780WDd(i, this.LIZJ, i2, new InterfaceC823770WDc() { // from class: X.0cIq
            /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
            @Override // X.InterfaceC823770WDc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick(android.view.View r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "v"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    X.0cIr r0 = r11.LIZ
                    X.0cIp r1 = r0.LJII
                    if (r1 == 0) goto L10
                    java.lang.String r0 = r0.LIZJ
                    r1.LLIILZL(r0)
                L10:
                    com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.DislikeFeedbackRequest r5 = new com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.DislikeFeedbackRequest
                    r5.<init>()
                    X.0cIr r0 = r11.LIZ
                    android.content.Context r6 = r0.LJ
                    com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig r7 = r0.LJFF
                    java.lang.String r0 = r0.LIZLLL
                    java.lang.String r8 = X.C547560LSt.LJFF(r0)
                    X.0cIr r4 = r11.LIZ
                    int r3 = r4.LIZ
                    int r2 = r4.LIZIZ
                    r1 = 1
                    if (r3 == r1) goto L3e
                    r0 = 2
                    if (r3 != r0) goto L44
                    if (r2 == 0) goto L3c
                    if (r2 != r1) goto L44
                    r9 = 2
                L32:
                    java.lang.String r0 = r4.LJI
                    java.lang.String r10 = X.C547560LSt.LJFF(r0)
                    r5.LIZ(r6, r7, r8, r9, r10)
                    return
                L3c:
                    r9 = 3
                    goto L32
                L3e:
                    if (r2 == 0) goto L46
                    if (r2 != r1) goto L44
                    r9 = 0
                    goto L32
                L44:
                    r9 = -1
                    goto L32
                L46:
                    r9 = 1
                    goto L32
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1010850cIq.onClick(android.view.View):void");
            }
        });
    }

    public C1010860cIr(int i, int i2, String itemText, String str, Context context, LongPressDialogConfig config, String str2, InterfaceC1010840cIp interfaceC1010840cIp) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = itemText;
        this.LIZLLL = str;
        this.LJ = context;
        this.LJFF = config;
        this.LJI = str2;
        this.LJII = interfaceC1010840cIp;
    }
}
