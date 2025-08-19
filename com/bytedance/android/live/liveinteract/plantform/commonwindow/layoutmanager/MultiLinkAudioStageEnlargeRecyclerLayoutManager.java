package com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager;

import X.C664340Puv;
import X.C667060PzJ;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkAudioStageEnlargeRecyclerLayoutManager extends MultiLinkRecyclerLayoutManagerV2 {
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.MultiLinkRecyclerLayoutManagerV2, X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIIZ(int i) {
        Object next;
        Iterator<T> it = this.a.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C664340Puv) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C664340Puv c664340Puv = (C664340Puv) next;
        if (c664340Puv == null) {
            return new Pair<>(0, 0);
        }
        if (i == 0) {
            return new Pair<>(Integer.valueOf(c664340Puv.LJ), Integer.valueOf((int) (c664340Puv.LJFF * 1.15d)));
        }
        return new Pair<>(Integer.valueOf(c664340Puv.LJ), Integer.valueOf(c664340Puv.LJFF));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkAudioStageEnlargeRecyclerLayoutManager(LinkWindowLayoutConfig linkWindowLayoutConfig, C667060PzJ layoutConfigResult) {
        super(linkWindowLayoutConfig, layoutConfigResult);
        Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "linkWindowLayoutConfig");
        Intrinsics.checkNotNullParameter(layoutConfigResult, "layoutConfigResult");
    }
}
