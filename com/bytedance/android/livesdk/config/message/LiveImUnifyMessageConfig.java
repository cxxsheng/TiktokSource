package com.bytedance.android.livesdk.config.message;

import X.C1407750md0;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.message.LiveImUnifyMessageConfig;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveImUnifyMessageConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("use_unify")
    public final boolean LIZ;

    @SerializedName("service")
    public final int LIZIZ;

    @SerializedName("method")
    public final int LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int getMethod() {
        return this.LIZJ;
    }

    public final int getService() {
        return this.LIZIZ;
    }

    public static final class Companion {
        public final LiveImUnifyMessageConfig getBroadcastGame() {
            LiveImUnifyMessageConfig value = new SSettingKey<LiveImUnifyMessageConfig>() { // from class: X.0mcw
                {
                    new LiveImUnifyMessageConfig();
                    new LiveImUnifyMessageConfig();
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }

    public final boolean useUnify() {
        if (this.LIZ && this.LIZIZ > 0 && this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public static final LiveImUnifyMessageConfig getFloatWindow() {
        Companion.getClass();
        LiveImUnifyMessageConfig value = new SSettingKey<LiveImUnifyMessageConfig>() { // from class: X.0mcy
            {
                new LiveImUnifyMessageConfig();
                new LiveImUnifyMessageConfig();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static final LiveImUnifyMessageConfig getPreview() {
        Companion.getClass();
        LiveImUnifyMessageConfig value = new SSettingKey<LiveImUnifyMessageConfig>() { // from class: X.0mcx
            {
                new LiveImUnifyMessageConfig();
                new LiveImUnifyMessageConfig();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @JvmStatic
    public static final LiveImUnifyMessageConfig getOuter(String scene) {
        String strLIZ;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<LiveImUnifyMessageConfig> listLIZ = new SSettingKey<C1407750md0>() { // from class: X.0mcz
            {
                new C1407750md0();
                new C1407750md0();
            }
        }.getValue().LIZ();
        Object obj = null;
        if (listLIZ == null) {
            return null;
        }
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            LiveImUnifyMessageConfig liveImUnifyMessageConfig = (LiveImUnifyMessageConfig) next;
            if (liveImUnifyMessageConfig != null) {
                strLIZ = liveImUnifyMessageConfig.LIZ();
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(strLIZ, scene)) {
                obj = next;
                break;
            }
        }
        return (LiveImUnifyMessageConfig) obj;
    }
}
