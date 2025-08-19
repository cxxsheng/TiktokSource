package com.bytedance.android.ec.hybrid.card.api;

import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.lynx.service.model.LynxServiceError;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IECLynxCardLifeCycle {

    public static final class DefaultImpls {
        public static void createViewDuration(IECLynxCardLifeCycle iECLynxCardLifeCycle, long j) {
        }

        public static void onCreateKitViewEnd(IECLynxCardLifeCycle iECLynxCardLifeCycle, long j) {
        }

        public static void onDestroy(IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        }

        public static void onFirstScreen(IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        }

        public static void onLoadFailed(IECLynxCardLifeCycle iECLynxCardLifeCycle, ECLynxCardErrorType type, Integer num, String str) {
            Intrinsics.checkNotNullParameter(type, "type");
        }

        public static void onLoadStart(IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        }

        public static void onLoadSuccess(IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        }

        public static void onPreCreateView(IECLynxCardLifeCycle iECLynxCardLifeCycle, boolean z) {
        }

        public static void onReceivedError(IECLynxCardLifeCycle iECLynxCardLifeCycle, LynxServiceError lynxServiceError) {
        }

        public static void onRuntimeReady(IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        }

        public static void onTimingSetup(IECLynxCardLifeCycle iECLynxCardLifeCycle, Map<String, ? extends Object> map) {
        }

        public static void onTimingSetupPref(IECLynxCardLifeCycle iECLynxCardLifeCycle, ECLynxCardPerfSession eCLynxCardPerfSession) {
        }

        public static void onTimingUpdatePref(IECLynxCardLifeCycle iECLynxCardLifeCycle, ECLynxCardPerfSession eCLynxCardPerfSession) {
        }

        public static void onTransDataTime(IECLynxCardLifeCycle iECLynxCardLifeCycle, long j, long j2) {
        }

        public static void useCache(IECLynxCardLifeCycle iECLynxCardLifeCycle, String cache) {
            Intrinsics.checkNotNullParameter(cache, "cache");
        }
    }

    void createViewDuration(long j);

    void onCreateKitViewEnd(long j);

    void onDestroy();

    void onFirstScreen();

    void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str);

    void onLoadStart();

    void onLoadSuccess();

    void onPreCreateView(boolean z);

    void onRealSuccess();

    void onReceivedError(LynxServiceError lynxServiceError);

    void onRuntimeReady();

    void onTimingSetup(Map<String, ? extends Object> map);

    void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession);

    void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession);

    void onTransDataTime(long j, long j2);

    void useCache(String str);

    public static class Base implements IECLynxCardLifeCycle {
        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void createViewDuration(long j) {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onFirstScreen() {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
            Intrinsics.checkNotNullParameter(type, "type");
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onLoadStart() {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onLoadSuccess() {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onRealSuccess() {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onRuntimeReady() {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onTimingSetup(Map<String, ? extends Object> map) {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void useCache(String cache) {
            Intrinsics.checkNotNullParameter(cache, "cache");
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onDestroy() {
            DefaultImpls.onDestroy(this);
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onCreateKitViewEnd(long j) {
            DefaultImpls.onCreateKitViewEnd(this, j);
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onPreCreateView(boolean z) {
            DefaultImpls.onPreCreateView(this, z);
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onReceivedError(LynxServiceError lynxServiceError) {
            DefaultImpls.onReceivedError(this, lynxServiceError);
        }

        @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
        public void onTransDataTime(long j, long j2) {
            DefaultImpls.onTransDataTime(this, j, j2);
        }
    }
}
