package X;

import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829080WXn implements QModel {
    public final IDanmakuController a;
    public final InterfaceC830620WbR b;
    public final String c;
    public InterfaceC829090WXo d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final C0XAI LIZ() {
        return this.a.LIZIZ();
    }

    public C829080WXn(IDanmakuController controller, InterfaceC830620WbR data, String str) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = controller;
        this.b = data;
        this.c = str;
    }
}
