package com.bytedance.android.livesdk.chatroom.utils;

import X.C0ZLT;
import X.C651402Zh;
import X.C903530ZPw;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class PlayLayoutSeiCache {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(465));
    public int LIZIZ;

    public final String LIZIZ(long j) {
        Boolean value = C0ZLT.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && j > 0) {
            String str = (String) ((C651402Zh) this.LIZ.getValue()).get(Long.valueOf(j));
            ((C651402Zh) this.LIZ.getValue()).LIZ(Long.valueOf(j));
            return str;
        }
        return null;
    }

    public final void LIZ(long j) {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        C903530ZPw c903530ZPwContext;
        String str;
        Boolean value = C0ZLT.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && j > 0 && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(j, false)) != null && (c903530ZPwContext = iLivePlayerClientCurPlayer.context()) != null && (str = c903530ZPwContext.LJIIL) != null && str.length() != 0) {
            if ((StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":2", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null)) && str != null) {
                ((C651402Zh) this.LIZ.getValue()).put(Long.valueOf(j), str);
                this.LIZIZ = 0;
                return;
            }
            int i = this.LIZIZ + 1;
            this.LIZIZ = i;
            if (i <= 10) {
                return;
            }
            C651402Zh c651402Zh = (C651402Zh) this.LIZ.getValue();
            synchronized (c651402Zh) {
                c651402Zh.LIZJ(-1);
            }
            this.LIZIZ = 0;
        }
    }
}
