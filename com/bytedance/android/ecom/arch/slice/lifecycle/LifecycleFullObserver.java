package com.bytedance.android.ecom.arch.slice.lifecycle;

import X.C09EN;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes53.dex */
public interface LifecycleFullObserver extends LifecycleEventObserver {
    void onCreate(LifecycleOwner lifecycleOwner);

    void onDestroy(LifecycleOwner lifecycleOwner);

    void onPause(LifecycleOwner lifecycleOwner);

    void onResume(LifecycleOwner lifecycleOwner);

    void onStart(LifecycleOwner lifecycleOwner);

    @Override // androidx.lifecycle.LifecycleEventObserver
    void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event);

    void onStop(LifecycleOwner lifecycleOwner);

    public static final class DefaultImpls {
        public static void onCreate(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner) {
        }

        public static void onDestroy(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner) {
        }

        public static void onPause(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner) {
        }

        public static void onResume(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner) {
        }

        public static void onStart(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner) {
        }

        public static void onStop(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner) {
        }

        public static void onStateChanged(LifecycleFullObserver lifecycleFullObserver, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            switch (C09EN.LIZ[event.ordinal()]) {
                case 1:
                    lifecycleFullObserver.onCreate(lifecycleOwner);
                    return;
                case 2:
                    lifecycleFullObserver.onStart(lifecycleOwner);
                    return;
                case 3:
                    lifecycleFullObserver.onResume(lifecycleOwner);
                    return;
                case 4:
                    lifecycleFullObserver.onPause(lifecycleOwner);
                    return;
                case 5:
                    lifecycleFullObserver.onStop(lifecycleOwner);
                    return;
                case 6:
                    lifecycleFullObserver.onDestroy(lifecycleOwner);
                    return;
                case 7:
                    throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                default:
                    return;
            }
        }
    }
}
