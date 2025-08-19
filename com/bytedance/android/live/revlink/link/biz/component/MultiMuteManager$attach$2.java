package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20523015Cf;
import X.C20926316ny;
import X.C21223317um;
import Y.AObjectS204S0200000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiMuteManager$attach$2 extends FunctionReferenceImpl implements Function1<List<? extends C20926316ny>, Unit> {
    public MultiMuteManager$attach$2(Object obj) {
        super(1, obj, MultiMuteManager.class, "refreshMuteStateSubscribe", "refreshMuteStateSubscribe(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C20926316ny> list) {
        invoke2((List<C20926316ny>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C20926316ny> list) {
        MultiMuteManager multiMuteManager = (MultiMuteManager) this.receiver;
        multiMuteManager.j.clear();
        if (list != null) {
            for (C20926316ny c20926316ny : list) {
                String strLIZ = C20523015Cf.LIZ(multiMuteManager);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add mic muteState subscribe for uid: ");
                sb.append(c20926316ny.LIZIZ);
                C21223317um.LIZ(strLIZ, StringBuilderCache.release(sb));
                DisposableKt.bind(C17AR.LJ(c20926316ny.LJI.LJI, false, new AObjectS204S0200000_43(multiMuteManager, c20926316ny, 45)), multiMuteManager.j);
            }
        }
    }
}
