package com.bytedance.android.livesdk.end;

import X.C950040ail;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveEndPageData {
    public static final C950040ail Companion = new Object() { // from class: X.0ail
    };
    public View content;
    public Object extraData;
    public int height;
    public Function0<Unit> onExit;
    public Function0<Unit> onHideFragmentCallback;
    public Function0<Unit> onShowFragmentCallback;
    public Function0<Unit> onUnloadCallback;
    public int width;
    public String topView = "";
    public List<Integer> margins = CollectionsKt__CollectionsKt.arrayListOf(0, 0, 0, 0);
    public List<String> hideViews = new ArrayList();

    public final View getContent() {
        return this.content;
    }

    public final Object getExtraData() {
        return this.extraData;
    }

    public final int getHeight() {
        return this.height;
    }

    public final List<String> getHideViews() {
        return this.hideViews;
    }

    public final List<Integer> getMargins() {
        return this.margins;
    }

    public final Function0<Unit> getOnExit() {
        return this.onExit;
    }

    public final Function0<Unit> getOnHideFragmentCallback() {
        return this.onHideFragmentCallback;
    }

    public final Function0<Unit> getOnShowFragmentCallback() {
        return this.onShowFragmentCallback;
    }

    public final Function0<Unit> getOnUnloadCallback() {
        return this.onUnloadCallback;
    }

    public final String getTopView() {
        return this.topView;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setContent(View view) {
        this.content = view;
    }

    public final void setExtraData(Object obj) {
        this.extraData = obj;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setOnExit(Function0<Unit> function0) {
        this.onExit = function0;
    }

    public final void setOnHideFragmentCallback(Function0<Unit> function0) {
        this.onHideFragmentCallback = function0;
    }

    public final void setOnShowFragmentCallback(Function0<Unit> function0) {
        this.onShowFragmentCallback = function0;
    }

    public final void setOnUnloadCallback(Function0<Unit> function0) {
        this.onUnloadCallback = function0;
    }

    public final void setTopView(String str) {
        this.topView = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setHideViews(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hideViews = list;
    }

    public final void setMargins(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.margins = list;
    }
}
