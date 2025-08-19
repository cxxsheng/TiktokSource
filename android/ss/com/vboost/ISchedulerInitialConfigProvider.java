package android.ss.com.vboost;

import android.content.Context;
import android.ss.com.vboost.VboostListener;
import java.util.HashSet;

/* loaded from: classes49.dex */
public interface ISchedulerInitialConfigProvider {
    HashSet<Integer> getAllowedScenes();

    VboostListener.VboostApplogListener getApplogListener();

    Context getContext();

    Integer getLogLevel();

    Boolean getSwitch();

    VboostListener.SystemListener getSystemListener();
}
