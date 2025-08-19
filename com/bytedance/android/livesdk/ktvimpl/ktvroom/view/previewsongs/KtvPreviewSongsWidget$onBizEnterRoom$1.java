package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs;

import X.AbstractC270340Abt;
import X.C0PZX;
import X.C0PZY;
import X.C1621630sBy;
import X.C270330Abs;
import X.C270350Abu;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvPreviewSongsWidget$onBizEnterRoom$1 extends FunctionReferenceImpl implements Function1<AbstractC270340Abt, Unit> {
    public KtvPreviewSongsWidget$onBizEnterRoom$1(Object obj) {
        super(1, obj, KtvPreviewSongsWidget.class, "onDownloadProgressUpdated", "onDownloadProgressUpdated(Lcom/bytedance/android/live/ktv/common/model/bean/DownloadProgressEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC270340Abt abstractC270340Abt) {
        invoke2(abstractC270340Abt);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC270340Abt p0) {
        KtvMusic music;
        int i;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        List<MusicPanel> list;
        Intrinsics.checkNotNullParameter(p0, "p0");
        KtvPreviewSongsWidget ktvPreviewSongsWidget = (KtvPreviewSongsWidget) this.receiver;
        ktvPreviewSongsWidget.getClass();
        MusicPanel musicPanel = p0.LIZ;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            long jLJIILIIL = music.LJIILIIL();
            C0PZX c0pzx = ktvPreviewSongsWidget.g;
            if (c0pzx != null && (list = c0pzx.c) != null) {
                Iterator it = ((ArrayList) list).iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((MusicPanel) it.next()).getMusic().LJIILIIL() == jLJIILIIL) {
                        break;
                    } else {
                        i++;
                    }
                }
                i = -1;
            } else {
                i = -1;
            }
            RecyclerView recyclerView = ktvPreviewSongsWidget.f;
            C0PZY c0pzy = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C0PZY) {
                c0pzy = (C0PZY) viewHolderFindViewHolderForAdapterPosition;
            }
            if (p0 instanceof C270350Abu) {
                if (c0pzy != null) {
                    c0pzy.c.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e28, 0));
                    c0pzy.c.setClickable(false);
                    return;
                }
                return;
            }
            if (p0 instanceof C270330Abs) {
                if (c0pzy == null) {
                    return;
                }
                c0pzy.h2();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
