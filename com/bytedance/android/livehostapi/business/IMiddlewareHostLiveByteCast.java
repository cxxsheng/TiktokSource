package com.bytedance.android.livehostapi.business;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface IMiddlewareHostLiveByteCast extends IService, ILiveCastSourceUIManager {

    /* renamed from: com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast$-CC, reason: invalid class name */
    /* loaded from: classes35.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$castEnabled(IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCast) {
            return true;
        }

        public static boolean $default$hostEntryEnable(IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCast) {
            return true;
        }

        public static boolean $default$useRouteOutCertIdToIntentReplay(IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCast, String scene, Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            return false;
        }
    }

    boolean castEnabled();

    boolean hostEntryEnable();

    void initCastUI();

    boolean useRouteOutCertIdToIntentReplay(String str, Context context, Intent intent);
}
