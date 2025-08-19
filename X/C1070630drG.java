package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.FollowGroup;
import com.ss.android.ugc.aweme.model.GroupType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070630drG {
    public static C1070640drH LIZ() {
        FollowGroup followGroup = new FollowGroup();
        followGroup.setId(0L);
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f11316e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        followGroup.setName(string);
        followGroup.setDesc(followGroup.getName());
        followGroup.setType("system");
        return new C1070640drH(followGroup, GroupType.ORDER_GROUP);
    }
}
