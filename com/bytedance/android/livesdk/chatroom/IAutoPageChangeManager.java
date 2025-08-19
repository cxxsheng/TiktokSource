package com.bytedance.android.livesdk.chatroom;

import X.AbstractC904960ZVj;
import android.content.Context;
import android.os.Bundle;

/* loaded from: classes23.dex */
public interface IAutoPageChangeManager {
    public static final Companion Companion = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
    }

    boolean isAutoPageChange();

    boolean isSlideUp();

    void notifyPageChange(boolean z);

    void reset();

    void setSlideUp(boolean z);

    int triggerAutoPageChange(Context context, Bundle bundle, String str, AbstractC904960ZVj abstractC904960ZVj, String str2);
}
