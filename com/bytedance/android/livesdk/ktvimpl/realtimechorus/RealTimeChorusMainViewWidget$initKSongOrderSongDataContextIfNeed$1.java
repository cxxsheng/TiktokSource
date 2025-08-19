package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class RealTimeChorusMainViewWidget$initKSongOrderSongDataContextIfNeed$1 extends FunctionReferenceImpl implements Function0<KtvModeOrderSongDataContext> {
    public static final RealTimeChorusMainViewWidget$initKSongOrderSongDataContextIfNeed$1 INSTANCE = new RealTimeChorusMainViewWidget$initKSongOrderSongDataContextIfNeed$1();

    public RealTimeChorusMainViewWidget$initKSongOrderSongDataContextIfNeed$1() {
        super(0, KtvModeOrderSongDataContext.class, "<init>", "<init>()V", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final KtvModeOrderSongDataContext invoke() {
        return new KtvModeOrderSongDataContext();
    }
}
