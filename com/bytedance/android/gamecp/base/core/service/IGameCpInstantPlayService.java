package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;
import android.content.Context;
import android.os.Bundle;

/* loaded from: classes35.dex */
public interface IGameCpInstantPlayService extends C0PEI {
    void openInteractionMobileGame(Context context, String str, Bundle bundle);

    void openTeamPlayMobileGame(Context context, String str, Bundle bundle);

    void openTeamPlayPanel(Context context, String str, Bundle bundle);
}
