package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import com.bytedance.android.livesdk.utils.TimeUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class IconServiceImpl$startCountDown$realTransformer$1 extends FunctionReferenceImpl implements Function1<Long, String> {
    public static final IconServiceImpl$startCountDown$realTransformer$1 INSTANCE = new IconServiceImpl$startCountDown$realTransformer$1();

    public IconServiceImpl$startCountDown$realTransformer$1() {
        super(1, TimeUtil.class, "second2SimpleString", "second2SimpleString(J)Ljava/lang/String;", 0);
    }

    public final String invoke(long j) {
        return TimeUtil.LIZLLL(j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Long l) {
        return invoke(l.longValue());
    }
}
