package com.amap.api.maps2d.model;

import android.graphics.Typeface;
import com.amap.api.interfaces.IText;
import com.amap.api.mapcore2d.aj;

/* loaded from: classes50.dex */
public final class Text {
    public IText a;

    public int getAlignX() {
        return this.a.getAlignX();
    }

    public int getAlignY() {
        return this.a.getAlignY();
    }

    public int getBackgroundColor() {
        return this.a.getBackgroundColor();
    }

    public int getFontColor() {
        return this.a.getFonrColor();
    }

    public int getFontSize() {
        return this.a.getFontSize();
    }

    public Object getObject() {
        return this.a.getObject();
    }

    public LatLng getPosition() {
        return this.a.getPosition();
    }

    public float getRotate() {
        return this.a.getRotate();
    }

    public String getText() {
        return this.a.getText();
    }

    public Typeface getTypeface() {
        return this.a.getTypeface();
    }

    public float getZIndex() {
        return this.a.getZIndex();
    }

    public boolean isVisible() {
        return this.a.isVisible();
    }

    public void remove() {
        this.a.remove();
    }

    public Text(aj ajVar) {
        this.a = ajVar;
    }

    public void setBackgroundColor(int i) {
        this.a.setBackgroundColor(i);
    }

    public void setFontColor(int i) {
        this.a.setFontColor(i);
    }

    public void setFontSize(int i) {
        this.a.setFontSize(i);
    }

    public void setObject(Object obj) {
        this.a.setObject(obj);
    }

    public void setPosition(LatLng latLng) {
        this.a.setPosition(latLng);
    }

    public void setRotate(float f) {
        this.a.setRotate(f);
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    public void setTypeface(Typeface typeface) {
        this.a.setTypeface(typeface);
    }

    public void setVisible(boolean z) {
        this.a.setVisible(z);
    }

    public void setZIndex(float f) {
        this.a.setZIndex(f);
    }

    public void setAlign(int i, int i2) {
        this.a.setAlign(i, i2);
    }
}
