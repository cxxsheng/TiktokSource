package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ECFrescoBindConfig {
    public final ControllerListener<? super ImageInfo> LIZ;
    public final Function1<? super DraweeController, Unit> LIZIZ;

    public ECFrescoBindConfig() {
        this((ECFrescoHelper.ECControllerListener) null, 3);
    }

    public /* synthetic */ ECFrescoBindConfig(ECFrescoHelper.ECControllerListener eCControllerListener, int i) {
        this((i & 1) != 0 ? null : eCControllerListener, (Function1<? super DraweeController, Unit>) null);
    }

    public ECFrescoBindConfig(ControllerListener<? super ImageInfo> controllerListener, Function1<? super DraweeController, Unit> function1) {
        this.LIZ = controllerListener;
        this.LIZIZ = function1;
    }
}
