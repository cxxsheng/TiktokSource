package com.bytedance.android.livesdk.interactivity.api;

import X.C1583960rDD;
import X.C1583980rDF;
import X.C1584020rDJ;
import X.InterfaceC1581650r9U;
import X.InterfaceC1584070rDO;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.ExpressionService")
/* loaded from: classes27.dex */
public interface IExpressionService extends IService {
    GradientEditText createEmojiEditText(Context context, int i);

    GradientEditText createEmojiEditText(Context context, int i, C1584020rDJ c1584020rDJ);

    View createEmojiSelectPanel(Context context, boolean z, int i, InterfaceC1584070rDO interfaceC1584070rDO);

    View createExpressionPanelV3(Context context, C1583980rDF c1583980rDF);

    View createNewEmojiSelectPanel(Context context, boolean z, int i, C1583960rDD c1583960rDD, InterfaceC1581650r9U interfaceC1581650r9U);
}
