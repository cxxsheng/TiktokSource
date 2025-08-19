package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.PunishFoldImageCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.PunishFoldImageCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570820MKf extends AbstractC570810MKe {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1696O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1696O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MKg
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                PunishFoldImageCellLogic punishFoldImageCellLogic = new PunishFoldImageCellLogic(this.LIZJ.f1696O);
                punishFoldImageCellLogic.setClass(BasicPunishFoldState.class, PunishFoldImageCellUI.class);
                ((ArrayList) this.LIZ).add(punishFoldImageCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570820MKf(final InjectionAware injectionAware, final C0MXR<? extends BaseContent> data) {
        new CellInteract(injectionAware, data) { // from class: X.0MKe
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
            public final boolean LJJIII(Message curMsg, boolean z) {
                Intrinsics.checkNotNullParameter(curMsg, "curMsg");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
            public final boolean LJJJJZ() {
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(injectionAware, data);
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC1709500uTh LJJJJZI(final com.bytedance.im.core.model.Message r10, final com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "message"
                    r2 = r10
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    int r5 = r2.getMsgType()
                    r0 = 8
                    if (r5 == r0) goto L51
                    r0 = 12
                    if (r5 == r0) goto L51
                    r0 = 27
                    r1 = 1
                    if (r5 == r0) goto L4c
                    r0 = 30
                    if (r5 == r0) goto L4c
                    r0 = 77
                    if (r5 == r0) goto L51
                    r0 = 108(0x6c, float:1.51E-43)
                    if (r5 == r0) goto L51
                    r0 = 111(0x6f, float:1.56E-43)
                    if (r5 == r0) goto L44
                    r0 = 168(0xa8, float:2.35E-43)
                    if (r5 == r0) goto L51
                    r0 = 116(0x74, float:1.63E-43)
                    if (r5 == r0) goto L44
                    r0 = 117(0x75, float:1.64E-43)
                    if (r5 == r0) goto L51
                L33:
                    r4 = 1
                L34:
                    r6 = r9
                    android.content.Context r7 = r6.LJIILLIIL()
                    boolean r8 = r6.LJJJJJL()
                    X.0MSU r1 = new X.0MSU
                    r3 = r11
                    r1.<init>(r3, r4, r5, r6, r7, r8)
                    return r1
                L44:
                    boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r2)
                    if (r0 == 0) goto L33
                    r4 = 0
                    goto L34
                L4c:
                    boolean r4 = X.C574620MYv.LIZJ(r2, r1)
                    goto L34
                L51:
                    boolean r4 = X.C1732790v5G.LJIIIIZZ(r2)
                    goto L34
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AbstractC570810MKe.LJJJJZI(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):X.0uTh");
            }
        };
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1696O = new C1704980uMP<>(injectionAware, data, this);
    }
}
