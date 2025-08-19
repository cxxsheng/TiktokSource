package com.byted.mgl.merge.dep.privacy.media;

import android.media.MediaRecorder;
import com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PrivacyMediaImpl implements IPrivacyMedia {
    public static final PrivacyMediaImpl INSTANCE = new PrivacyMediaImpl();

    /* renamed from: com_byted_mgl_merge_dep_privacy_media_PrivacyMediaImpl_-1762450972_android_media_MediaRecorder_start, reason: not valid java name */
    public static void m252xd0c0263(MediaRecorder mediaRecorder) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100502, mediaRecorder)) {
            mediaRecorder.start();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100502, mediaRecorder, objArr)) {
            mediaRecorder.start();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1762450972);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100502, "android/media/MediaRecorder", "start", mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100502, "android/media/MediaRecorder", "start", mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.start();
            heliosApiHook.postInvoke(100502, "android/media/MediaRecorder", "start", mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_byted_mgl_merge_dep_privacy_media_PrivacyMediaImpl_-1868667516_android_media_MediaRecorder_stop, reason: not valid java name */
    public static void m253xacf6645c(MediaRecorder mediaRecorder) throws IllegalStateException {
        if (HeliosOptimize.shouldSkip(100503, mediaRecorder)) {
            mediaRecorder.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100503, mediaRecorder, objArr)) {
            mediaRecorder.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1868667516);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100503, "android/media/MediaRecorder", "stop", mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100503, "android/media/MediaRecorder", "stop", mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.stop();
            heliosApiHook.postInvoke(100503, "android/media/MediaRecorder", "stop", mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_byted_mgl_merge_dep_privacy_media_PrivacyMediaImpl_-781613687_android_media_MediaRecorder_release, reason: not valid java name */
    public static void m254x95f7ab6c(MediaRecorder mediaRecorder) {
        if (HeliosOptimize.shouldSkip(100501, mediaRecorder)) {
            mediaRecorder.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100501, mediaRecorder, objArr)) {
            mediaRecorder.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-781613687);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100501, "android/media/MediaRecorder", BuildConfig.BUILD_TYPE, mediaRecorder, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100501, "android/media/MediaRecorder", BuildConfig.BUILD_TYPE, mediaRecorder, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            mediaRecorder.release();
            heliosApiHook.postInvoke(100501, "android/media/MediaRecorder", BuildConfig.BUILD_TYPE, mediaRecorder, objArr, null, extraInfo, true);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia
    public void release(MediaRecorder mediaRecorder, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.media", StringBuilderCache.release(sb));
        if (mediaRecorder != null) {
            m254x95f7ab6c(mediaRecorder);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia
    public void start(MediaRecorder mediaRecorder, String token) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.media", StringBuilderCache.release(sb));
        if (mediaRecorder != null) {
            m252xd0c0263(mediaRecorder);
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.media.IPrivacyMedia
    public void stop(MediaRecorder mediaRecorder, String token) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.media", StringBuilderCache.release(sb));
        if (mediaRecorder != null) {
            m253xacf6645c(mediaRecorder);
        }
    }
}
