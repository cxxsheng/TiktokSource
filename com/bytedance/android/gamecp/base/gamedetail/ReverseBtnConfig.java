package com.bytedance.android.gamecp.base.gamedetail;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.Pair;

/* loaded from: classes35.dex */
public interface ReverseBtnConfig {
    int LIZ(Context context);

    int LIZIZ(Context context);

    Integer LIZJ(Context context);

    String LIZLLL(Context context);

    Integer LJ(Context context);

    Drawable LJFF(Context context);

    Drawable getBackground(Context context);

    Pair<Integer, Integer> getBackgroundAnimColor(Context context);

    Pair<Integer, Integer> getMainTextAnimColor(Context context);

    Pair<Integer, Integer> getStrokeAnimColor(Context context);

    float getStrokeWidth(Context context);

    Integer getSubColor(Context context);

    Pair<Integer, Integer> getSubTextAnimColor(Context context);
}
