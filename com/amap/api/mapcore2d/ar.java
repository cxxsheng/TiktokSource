package com.amap.api.mapcore2d;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.amap.api.interfaces.IAMap;
import com.amap.api.interfaces.IMapFragmentDelegate;
import com.amap.api.maps2d.AMapOptions;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.CameraPosition;

/* loaded from: classes41.dex */
public class ar implements IMapFragmentDelegate {
    public static volatile Context a;
    public IAMap b;
    public AMapOptions c;

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public boolean isReady() {
        return false;
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onDestroyView() {
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onLowMemory() {
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onPause() {
        IAMap iAMap = this.b;
        if (iAMap != null) {
            iAMap.onPause();
        }
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onResume() {
        IAMap iAMap = this.b;
        if (iAMap != null) {
            iAMap.onResume();
        }
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public IAMap getMap() {
        if (this.b == null) {
            if (a != null) {
                a();
                this.b = new b(a);
            } else {
                throw new NullPointerException("Context 为 null 请在地图调用之前 使用 MapsInitializer.initialize(Context paramContext) 来设置Context");
            }
        }
        return this.b;
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onDestroy() {
        if (getMap() != null) {
            getMap().clear();
            getMap().destroy();
        }
        setContext(null);
    }

    public void a() {
        int i = a.getResources().getDisplayMetrics().densityDpi;
        q.l = i;
        if (i > 320) {
            if (i <= 480) {
                q.j = 384;
            } else {
                q.j = 512;
            }
        } else {
            q.j = 256;
        }
        if (i <= 120) {
            q.a = 0.5f;
        } else if (i <= 160) {
            q.a = 0.6f;
            q.a(18);
        } else if (i <= 240) {
            q.a = 0.87f;
        } else if (i <= 320) {
            q.a = 1.0f;
        } else if (i <= 480) {
            q.a = 1.5f;
        } else {
            q.a = 1.8f;
        }
        if (q.a <= 0.6f) {
            q.c = 18;
        }
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void setContext(Context context) {
        a(context);
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void setOptions(AMapOptions aMapOptions) {
        this.c = aMapOptions;
    }

    private void a(Context context) {
        if (context != null) {
            a = context.getApplicationContext();
        }
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onCreate(Bundle bundle) {
        ck.a("MapFragmentDelegateImp", "onCreate", 113);
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onSaveInstanceState(Bundle bundle) {
        if (this.b != null) {
            if (this.c == null) {
                this.c = new AMapOptions();
            }
            AMapOptions aMapOptions = this.c;
            aMapOptions.camera(getMap().getCameraPosition());
            this.c = aMapOptions;
            if (bundle != null) {
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    this.c.writeToParcel(parcelObtain, 0);
                    bundle.putByteArray("MapOptions", parcelObtain.marshall());
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    public void a(AMapOptions aMapOptions) {
        if (aMapOptions != null && this.b != null) {
            CameraPosition camera = aMapOptions.getCamera();
            if (camera != null) {
                this.b.moveCamera(new CameraUpdate(m.a(camera.target, camera.zoom, camera.bearing, camera.tilt)));
            }
            UiSettings aMapUiSettings = this.b.getAMapUiSettings();
            aMapUiSettings.setScrollGesturesEnabled(aMapOptions.getScrollGesturesEnabled().booleanValue());
            aMapUiSettings.setZoomControlsEnabled(aMapOptions.getZoomControlsEnabled().booleanValue());
            aMapUiSettings.setZoomGesturesEnabled(aMapOptions.getZoomGesturesEnabled().booleanValue());
            aMapUiSettings.setCompassEnabled(aMapOptions.getCompassEnabled().booleanValue());
            aMapUiSettings.setScaleControlsEnabled(aMapOptions.getScaleControlsEnabled().booleanValue());
            aMapUiSettings.setLogoPosition(aMapOptions.getLogoPosition());
            this.b.setMapType(aMapOptions.getMapType());
            this.b.setZOrderOnTop(aMapOptions.getZOrderOnTop().booleanValue());
        }
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public void onInflate(Activity activity, AMapOptions aMapOptions, Bundle bundle) {
        setContext(activity);
        this.c = aMapOptions;
    }

    @Override // com.amap.api.interfaces.IMapFragmentDelegate
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        byte[] byteArray;
        if (this.b == null) {
            if (a == null && layoutInflater != null) {
                setContext(layoutInflater.getContext().getApplicationContext());
            }
            if (a != null) {
                a();
                this.b = new b(a);
            } else {
                throw new NullPointerException("Context 为 null 请在地图调用之前 使用 MapsInitializer.initialize(Context paramContext) 来设置Context");
            }
        }
        try {
            if (this.c == null && bundle != null && (byteArray = bundle.getByteArray("MapOptions")) != null) {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(byteArray, 0, byteArray.length);
                parcelObtain.setDataPosition(0);
                this.c = AMapOptions.CREATOR.createFromParcel(parcelObtain);
            }
            a(this.c);
            ck.a("MapFragmentDelegateImp", "onCreateView", 113);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return this.b.getView();
    }
}
