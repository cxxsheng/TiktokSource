package com.bytedance.android.livesdk.chatroom.utils;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class LiveSceneDisableProfilePagingUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveSceneDisableProfilePagingUtil$config$2) new Function0<List<? extends String>>() { // from class: com.bytedance.android.livesdk.chatroom.utils.LiveSceneDisableProfilePagingUtil$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            return new SSettingKey<List<? extends String>>() { // from class: X.01jQ
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
        }
    });

    @JvmStatic
    public static final boolean LIZ(String str, String str2) {
        List list;
        if (str == null || str2 == null || (list = (List) LIZ.getValue()) == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        if (!list.contains(StringBuilderCache.release(sb))) {
            return false;
        }
        return true;
    }
}
