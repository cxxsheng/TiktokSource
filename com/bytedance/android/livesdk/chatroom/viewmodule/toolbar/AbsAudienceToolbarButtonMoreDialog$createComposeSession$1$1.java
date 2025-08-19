package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class AbsAudienceToolbarButtonMoreDialog$createComposeSession$1$1 extends FunctionReferenceImpl implements Function1<Integer, View> {
    public AbsAudienceToolbarButtonMoreDialog$createComposeSession$1$1(Object obj) {
        super(1, obj, AbsAudienceToolbarButtonMoreDialog.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ View invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final View invoke(int i) {
        return ((AppCompatDialog) this.receiver).findViewById(i);
    }
}
