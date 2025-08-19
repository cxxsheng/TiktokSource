package com.bytedance.android.ec.sdk.plugin;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes7.dex */
public class PluginContextWrapper extends ContextWrapper {
    public LayoutInflater mInflater;
    public final Context mThemeContext;

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.mThemeContext.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.mThemeContext.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return this.mThemeContext.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        this.mThemeContext.setTheme(i);
    }

    public PluginContextWrapper(Context context) {
        super(context);
        this.mThemeContext = new ContextThemeWrapper(getApplicationContext(), R.style.__res_0x7f120234);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.mInflater == null) {
            this.mInflater = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.mInflater;
    }
}
