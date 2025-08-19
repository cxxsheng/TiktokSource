package com.bytedance.android.ec.common.api.card.anim;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public interface IBottomRightAnimController {
    void onDestroy();

    void postHideLinkAnimation(String str, View view, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04);

    void postShowLinkAnimation(String str, View view, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04);
}
