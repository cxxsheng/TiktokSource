package com.bytedance.android.livesdk.chatroom.room.backend;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes16.dex */
public interface ILiveRoomBackendUtils {
    void LIZ();

    void clearApiStartTimestamp();

    String createEnterRoomBizParams(Bundle bundle);

    BackendGeneratedData generateBackendWrapperData(long j, Object obj);

    long getApiStartTimestamp(long j);

    <T> void runBackend(long j, Object obj, Class<T> cls, Function0<Unit> function0, Function2<? super Long, ? super String, Unit> function2, Function3<? super T, ? super BackendGeneratedData, ? super BackendItem, Unit> function3, Function3<? super List<? extends T>, ? super BackendGeneratedData, ? super BackendItem, Unit> function32, LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, boolean z, boolean z2, boolean z3);

    <T> void runPreBackend(long j, Class<T> cls, Function2<? super T, ? super Room, Unit> function2);

    void setBackRoomDataIfNeed(Object obj, long j, LifecycleOwner lifecycleOwner);

    void tryToRegisterBackendServiceWithSettings(IBackendHandler iBackendHandler);

    void tryUnRegisterBackendServiceWithSettings(Class<?> cls);

    void updateApiStartTimestamp(long j, long j2);

    void updateEnterRoomTime(Object obj, Bundle bundle);

    /* loaded from: classes34.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void runBackend$default(ILiveRoomBackendUtils iLiveRoomBackendUtils, long j, Object obj, Class cls, Function0 function0, Function2 function2, Function3 function3, Function3 function32, LifecycleOwner lifecycleOwner, CompositeDisposable compositeDisposable, boolean z, boolean z2, boolean z3, int i, Object obj2) {
            boolean z4 = z3;
            boolean z5 = z2;
            boolean z6 = z;
            LifecycleOwner lifecycleOwner2 = lifecycleOwner;
            Function3 function33 = function3;
            Function2 function22 = function2;
            Function0 function02 = function0;
            Function3 function34 = function32;
            Object obj3 = obj;
            if (obj2 == null) {
                CompositeDisposable compositeDisposable2 = null;
                if ((i & 2) != 0) {
                    obj3 = null;
                }
                if ((i & 8) != 0) {
                    function02 = null;
                }
                if ((i & 16) != 0) {
                    function22 = null;
                }
                if ((i & 32) != 0) {
                    function33 = null;
                }
                if ((i & 64) != 0) {
                    function34 = null;
                }
                if ((i & 128) != 0) {
                    lifecycleOwner2 = null;
                }
                if ((i & 256) == 0) {
                    compositeDisposable2 = compositeDisposable;
                }
                if ((i & 512) != 0) {
                    z6 = true;
                }
                if ((i & 1024) != 0) {
                    z5 = false;
                }
                if ((i & 2048) != 0) {
                    z4 = false;
                }
                iLiveRoomBackendUtils.runBackend(j, obj3, cls, function02, function22, function33, function34, lifecycleOwner2, compositeDisposable2, z6, z5, z4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runBackend");
        }
    }
}
