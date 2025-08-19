package com.bytedance.android.ec.adapter.api.browser;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IExternalLiveLynxCallbackAdapter {
    boolean enableInvoke(String str, JSONObject jSONObject, String str2);

    boolean onFallback(int i, String str);

    void onFirstScreen(View view);

    void onInnerFallback(int i, String str);

    void onLoadFailed(View view, String str);

    void onLoadSuccess(View view);

    void onPageStart(View view, String str);

    void onReceivedError(View view, String str);

    void onRuntimeReady(View view);

    void onScrollStart(View view, LiveLynxScrollInfo liveLynxScrollInfo);

    void onScrollStop(View view, LiveLynxScrollInfo liveLynxScrollInfo);

    void onTemplateLoaded(View view, boolean z);

    void onTemplateLoaded(View view, boolean z, String str);

    /* loaded from: classes7.dex */
    public static final class LiveLynxScrollInfo {
        public final String LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LiveLynxScrollInfo) {
                return CheckNpe.checkEqual(((LiveLynxScrollInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("IExternalLiveLynxCallbackAdapter$LiveLynxScrollInfo:%s,%s", LIZ());
        }

        public final String getScrollMonitorTag() {
            return this.LIZIZ;
        }

        public final String getTagName() {
            return this.LIZ;
        }

        public LiveLynxScrollInfo(String tagName, String scrollMonitorTag) {
            Intrinsics.checkNotNullParameter(tagName, "tagName");
            Intrinsics.checkNotNullParameter(scrollMonitorTag, "scrollMonitorTag");
            this.LIZ = tagName;
            this.LIZIZ = scrollMonitorTag;
        }
    }
}
