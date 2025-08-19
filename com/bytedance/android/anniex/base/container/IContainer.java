package com.bytedance.android.anniex.base.container;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;

/* loaded from: classes26.dex */
public interface IContainer {
    @Deprecated(message = "迫不得已加的下沉接口，内部重构使用，外部千万不要使用，出了问题不负责修复")
    void bindContainerId(String str);

    boolean canBackPress();

    boolean canGoBack();

    void close();

    void enterBackground();

    void enterForeground();

    void finish();

    @Deprecated(level = DeprecationLevel.WARNING, message = "This function will be deleted in future")
    ISchemaData generateSchemaData(String str);

    LaunchMode getBDXLaunchMode();

    String getBDXTag();

    String getBid();

    String getContainerId();

    ContextProviderFactory getContextProviderFactory();

    ISchemaData getCurrentSchema();

    @Deprecated(message = "实现不稳定，仅容器内部使用，外部千万不要使用，出了问题不负责修复")
    String getCurrentUrl();

    @Deprecated(level = DeprecationLevel.WARNING, message = "This function will be deleted in future")
    KitType getKitType();

    View getKitView();

    Map<String, Long> getPerfMap();

    @Deprecated(level = DeprecationLevel.WARNING, message = "This function will be deleted in future")
    ISchemaData getSchemaData();

    Context getSystemContext();

    String getViewType();

    WeakReference<Context> getWeakContext();

    void goBack();

    void hideError();

    void hideLoading();

    void interceptBackPress(boolean z);

    void loadSchema(String str, Map<String, ? extends Object> map);

    void onAttachToWindow();

    void onCreate(Bundle bundle);

    void onEngineReady(ContextProviderFactory contextProviderFactory);

    void onVisibleChange(boolean z, Boolean bool);

    <T> void registerWeakHolder(Class<T> cls, T t2);

    void release();

    void reload(Map<String, ? extends Object> map);

    void reloadTemplate(Map<String, ? extends Object> map);

    @Deprecated(level = DeprecationLevel.WARNING, message = "This function will be deleted in future")
    void sendEvent(IEvent iEvent);

    void showError();

    void showLoading();

    void updateData(String str);

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);

    void updateScreenMetrics(int i, int i2);
}
