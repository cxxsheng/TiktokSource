package X;

import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.IMSdkOptionsRetryConfig;
import com.bytedance.im.core.client.OptimizeConvListPullConfig;
import com.bytedance.im.core.client.RecentLinkConfig;
import com.bytedance.im.core.dependency.config.IMInitV2SlowdownConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyInitV2SlowdownConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptimizeConvListPullConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRecentLinkConfig;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySdkOptionsRetryConfig;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20403714ls implements IMProxyOptions {
    public final IMOptions LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void LIZJ(C1101040eeJ pigeonTempFix) {
        Intrinsics.checkNotNullParameter(pigeonTempFix, "pigeonTempFix");
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setAutoReportUnreadCount(boolean z, boolean z2) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setEnableDBFlowLog(boolean z) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setNotCallbackWhenSnapshotIsEmpty(boolean z) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setSnapshotMode(boolean z) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final boolean LIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final int getHttpContentType() {
        return this.LIZ.httpContentType;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setIsNetChangePullMsg(boolean z) {
        this.LIZJ = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setIsSwitchToForegroundPullMsg(boolean z) {
        this.LIZIZ = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setAuthType(int i) {
        this.LIZ.authType = i;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setBizRoleWhenFetchConvReadInfo(Map<Integer, String[]> map) {
        this.LIZ.bizRoleWhenFetchConvReadInfo = map;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setDelConversationJudgeIndex(boolean z) {
        this.LIZ.delConversationJudgeIndex = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setDisableAck(boolean z) {
        this.LIZ.disableAck = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setDisableReportMetrics(boolean z) {
        this.LIZ.disableReportMetrics = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setEnableTrimSubConversation(boolean z) {
        this.LIZ.enableTrimSubConversation = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setEnableWal(boolean z) {
        this.LIZ.enableWal = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setGetConvFromDatabaseBeforeCreate(boolean z) {
        this.LIZ.getConvFromDatabaseBeforeCreate = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setIgnoreLocalIndexReadStatus(boolean z) {
        this.LIZ.ignoreLocalIndexReadStatus = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setIsOpenReadInfoQuery(boolean z) {
        this.LIZ.isOpenReadInfoQuery = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setLoadFullMemberInfoIntoConversation(boolean z) {
        this.LIZ.loadFullMemberInfoIntoConversation = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setLogMode(int i) {
        this.LIZ.logMode = i;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setLogOpen(boolean z) {
        this.LIZ.logOpen = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setMessageModelReadIndexQueryInterval(long j) {
        this.LIZ.messageModelReadIndexQueryInterval = j;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setMsgOrderIndexMode(int i) {
        this.LIZ.msgOrderIndexMode = i;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setNeedMsgCallbackWhenConvMiss(boolean z) {
        this.LIZ.isNeedMsgCallbackWhenConvMiss = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setNoWsPullMsg(boolean z) {
        this.LIZ.isAutoPollingWhenNoWs = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setOpenMultiAppId(boolean z) {
        this.LIZ.openMultiAppId = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setPaginationLoad(boolean z) {
        this.LIZ.paginationLoad = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setPreloadConversationLimit(int i) {
        this.LIZ.preloadConversationLimit = i;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setPullConversationMode(int i) {
        this.LIZ.pullConversationMode = i;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setReportUnreadCountByInbox(boolean z) {
        this.LIZ.reportUnreadCountByInbox = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setUseNewUnreadCount(boolean z) {
        this.LIZ.useNewUnreadCount = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setUseThreadHandlerOpt(boolean z) {
        this.LIZ.handlerThreadOp = z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setVersionCode(int i) {
        this.LIZ.versionCode = i;
    }

    public C20403714ls(IMOptions imOptions) {
        Intrinsics.checkNotNullParameter(imOptions, "imOptions");
        this.LIZ = imOptions;
        this.LIZIZ = true;
        this.LIZJ = true;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setDefaultExecutor(ExecutorService executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ.defaultExecutor = executor;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setHttpHost(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ.httpHost = host;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setPassWord(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.LIZ.passWord = password;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setSupportInboxType(int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.LIZ.supportInboxType = array;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setIMInitV2SlowdownConfig(IMProxyInitV2SlowdownConfig imInitV2SlowdownConfig) {
        Intrinsics.checkNotNullParameter(imInitV2SlowdownConfig, "imInitV2SlowdownConfig");
        IMInitV2SlowdownConfig iMInitV2SlowdownConfig = this.LIZ.imInitV2SlowdownConfig;
        imInitV2SlowdownConfig.getClass();
        iMInitV2SlowdownConfig.enableSlowdown = false;
        iMInitV2SlowdownConfig.slowdownLevel1PageSize = imInitV2SlowdownConfig.LIZ;
        iMInitV2SlowdownConfig.slowdownLevel1Duration = imInitV2SlowdownConfig.LIZIZ;
        iMInitV2SlowdownConfig.slowdownLevel2PageSize = imInitV2SlowdownConfig.LIZLLL;
        iMInitV2SlowdownConfig.slowdownLevel2Duration = imInitV2SlowdownConfig.LIZJ;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setOptimizePullConfig(IMProxyOptimizeConvListPullConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IMOptions iMOptions = this.LIZ;
        OptimizeConvListPullConfig optimizeConvListPullConfig = new OptimizeConvListPullConfig();
        optimizeConvListPullConfig.fullInfoOptimizeEnable = config.getFullInfoOptimizeEnable();
        optimizeConvListPullConfig.batchQueryEnableAndQueryLimit = config.getBatchQueryEnableAndQueryLimit();
        iMOptions.optimizeConvListPullConfig = optimizeConvListPullConfig;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setImSdkOptionsRetryConfig(IMProxySdkOptionsRetryConfig imProxySdkOptionsRetryConfig) {
        Intrinsics.checkNotNullParameter(imProxySdkOptionsRetryConfig, "imProxySdkOptionsRetryConfig");
        IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig = this.LIZ.retryConfig;
        imProxySdkOptionsRetryConfig.getClass();
        iMSdkOptionsRetryConfig.setEnable(false);
        IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig2 = this.LIZ.retryConfig;
        Map<String, Integer> httpRetryNumMap = imProxySdkOptionsRetryConfig.LIZ;
        Intrinsics.checkNotNullExpressionValue(httpRetryNumMap, "httpRetryNumMap");
        iMSdkOptionsRetryConfig2.setHttpRetryNumMap(httpRetryNumMap);
        IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig3 = this.LIZ.retryConfig;
        Map<String, Integer> httpRetryIntervalMap = imProxySdkOptionsRetryConfig.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(httpRetryIntervalMap, "httpRetryIntervalMap");
        iMSdkOptionsRetryConfig3.setHttpRetryIntervalMap(httpRetryIntervalMap);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setRecentLinkConfig(IMProxyRecentLinkConfig recentLinkConfig) {
        Intrinsics.checkNotNullParameter(recentLinkConfig, "recentLinkConfig");
        RecentLinkConfig recentLinkConfig2 = this.LIZ.recentLinkConfig;
        recentLinkConfig2.enable = recentLinkConfig.enable;
        recentLinkConfig2.fallbackStrategy = recentLinkConfig.fallbackStrategy;
        recentLinkConfig2.migrateAtLeastOneInbox = recentLinkConfig.migrateAtLeastOneInbox;
        recentLinkConfig2.pullFromNetIfNoIndexV2 = recentLinkConfig.pullFromNetIfNoIndexV2;
        recentLinkConfig2.loadNewerOnFetchConversationInfo = recentLinkConfig.loadNewerOnFetchConversationInfo;
        recentLinkConfig2.pullMoreMsgWhenInit = recentLinkConfig.pullMoreMsgWhenInit;
        recentLinkConfig2.maxPullToOldWhenRepair = recentLinkConfig.maxPullToOldWhenRepair;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions
    public final void setReportTaskInfoConfig(int i, int i2) {
        this.LIZ.reportDBInfoConfig.enable = i2;
    }
}
